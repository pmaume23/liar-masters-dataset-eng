error id: file://<WORKSPACE>/src/main/scala/com/physie/nodes/LoadTestData.scala:[1880..1881) in Input.VirtualFile("file://<WORKSPACE>/src/main/scala/com/physie/nodes/LoadTestData.scala", "package com.physie.nodes

import org.slf4j.LoggerFactory
import com.physie.helpers.SparkSessionHelper
import org.apache.spark.sql.{DataFrame, SparkSession}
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
    def 

}
")
file://<WORKSPACE>/file:<WORKSPACE>/src/main/scala/com/physie/nodes/LoadTestData.scala
file://<WORKSPACE>/src/main/scala/com/physie/nodes/LoadTestData.scala:53: error: expected identifier; obtained rbrace
}
^
#### Short summary: 

expected identifier; obtained rbrace