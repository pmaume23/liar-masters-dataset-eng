package com.physie.nodes

import org.slf4j.LoggerFactory
import com.physie.helpers.SparkSessionHelper
import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions.{lower, regexp_replace, trim}
import java.nio.file.{Files, Paths}

class LoadTestData {
  private val logger = LoggerFactory.getLogger(getClass)
  // logger.info("Initializing LoadTestData node")

  // Load data using Spark and return DataFrame
  def loadData(relativeOrResourcePath: String): DataFrame = {
    val spark: SparkSession = SparkSessionHelper.createSparkSession("LoadTestDataApp")

    // Try to resolve as classpath resource first
    val resolvedPathOpt = Option(getClass.getClassLoader.getResource(relativeOrResourcePath))
      .map(_.getPath)
      .orElse {
        // Fall back to filesystem path
        val p = Paths.get(relativeOrResourcePath)
        if (Files.exists(p)) Some(p.toString) else None
      }

    val finalPath = resolvedPathOpt.getOrElse {
      val msg = s"Data file not found (classpath or filesystem): $relativeOrResourcePath"
      logger.error(msg)
      throw new IllegalArgumentException(msg)
    }

    logger.info(s"Loading test data from $finalPath")
    val df = spark.read
      .option("header", "true")
      .option("inferSchema", "true")
      .option("escape", "\"")           // Handle escaped quotes
      .option("quote", "\"")            // Quote character
      .option("multiLine", "true")      // Allow fields to span multiple lines
      .option("mode", "PERMISSIVE")     // Handle malformed rows gracefully
      .csv(finalPath)

    logger.info(s"Loaded DataFrame with rows=${df.count()} cols=${df.columns.length}")
    df
  }

  /**
    * A function to extract two columns namely statement and label-liar
    * Rename statement to text and label-liar to label
    * change the values in label to lower case
    * Use distinct_labels_train.csv to map labels to integers
    */
    def extractAndRenameColumns(label_relativ_path: String, liar_relative_path: String): DataFrame = {
      val spark: SparkSession = SparkSessionHelper.createSparkSession("ExtractAndRenameColumnsApp")
      import spark.implicits._

      // Load distinct labels mapping
      val labelsValidatedPath = validate_path(label_relativ_path)
      val labelsDF = spark.read
        .option("header", "true")
        .option("inferSchema", "true")
        .csv(labelsValidatedPath)
        .withColumnRenamed("value", "label_index")
        .withColumnRenamed("label", "label_liar")

      //Load liar dataset
      val liarValidatedPath = validate_path(liar_relative_path)
      val df = spark.read
        .option("header", "true")
        .option("inferSchema", "true")
        .option("escape", "\"")           // Handle escaped quotes
        .option("quote", "\"")            // Quote character
        .option("multiLine", "true")      // Allow fields to span multiple lines
        .option("mode", "PERMISSIVE")     // Handle malformed rows gracefully
        .csv(liarValidatedPath)


      // Extract and rename columns
      val extractedDF = df.select($"statement", $"label-liar".as("label_liar"))
        .withColumnRenamed("statement", "text")
        .withColumn("label_liar", lower($"label_liar"))


      // Clean up extra quotes
      val cleanedDF = extractedDF
      .withColumn("text", regexp_replace($"text", "^\"|\"$", ""))
      .withColumn("text", regexp_replace($"text", "\\\\\"", "\""))
      .withColumn("text", trim($"text"))

      // Join with labelsDF to get label indices
      val resultDF = cleanedDF.join(labelsDF, Seq("label_liar"), "left")
        .select("text", "label_index")
        .drop("label_liar")

      resultDF
    }

    def validate_path(path: String): String = {
      // Try to resolve as classpath resource first
      val resolvedPathOpt = Option(getClass.getClassLoader.getResource(path))
      .map(_.getPath)
      .orElse {
        // Fall back to filesystem path
        val p = Paths.get(path)
        if (Files.exists(p)) Some(p.toString) else None
        }
      
      val finalPath = resolvedPathOpt.getOrElse {
        val msg = s"Data file not found (classpath or filesystem): $path"
        logger.error(msg)
        throw new IllegalArgumentException(msg)
        }
        finalPath
    }

}
