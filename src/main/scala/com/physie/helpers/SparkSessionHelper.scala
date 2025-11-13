package com.physie.helpers

import org.apache.spark.sql.SparkSession

object SparkSessionHelper {
  def createSparkSession(appName: String): SparkSession = {
    SparkSession.builder()
      .appName(appName)
      .master("local[*]") // Use local mode for testing; adjust as needed
      .getOrCreate()
  }
}