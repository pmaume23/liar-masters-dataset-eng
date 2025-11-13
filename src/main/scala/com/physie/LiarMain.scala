package com.physie

import com.physie.nodes.LoadTestData
import org.apache.spark.sql.DataFrame

/**
 * @author ${Physiwell Maume}
 */
object LiarMain extends App {
  println("This is a test")

  //Call LoadTestData to load some test data
  val loadTestData = new LoadTestData()
  // val df: DataFrame = loadTestData.loadData("src/main/resources/liar_valid.csv")
  // println(s"Rows: ${df.count()}, Columns: ${df.columns.mkString(", ")}")
  // df.show(10)
  // df.printSchema()
  
  // //Save the distinct values to a text file
  // import java.nio.file.{Files, Paths}
  // import java.nio.charset.StandardCharsets
  // val outputPath = Paths.get("/Users/physiwellmaume/Desktop/Projects/liar-masters-dataset-eng/src/main/output/distinct_labels_valid.txt")
  // Files.write(outputPath, distinctLabels.mkString("\n").getBytes(StandardCharsets.UTF_8))
  // println(s"Distinct labels saved to $outputPath")

  // Extract and rename columns
  val transformedDF: DataFrame = loadTestData.extractAndRenameColumns(
    "src/main/output/distinct_labels.csv",
    "src/main/resources/liar_train.csv"
  )
  transformedDF.show(10)
  transformedDF.printSchema()

  //Save the transformed DataFrame to a CSV file
  val transformedOutputPath = "src/main/output/transformed_liar_train.csv"
  transformedDF.write
    .option("header", "true")
    .csv(transformedOutputPath)
  println(s"Transformed DataFrame saved to $transformedOutputPath")
 
}
