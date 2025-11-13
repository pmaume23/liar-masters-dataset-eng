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
