#!/bin/bash

echo "Creating S3 bucket..."
awslocal s3 mb s3://product-platform-media

echo "Creating SQS queue..."
awslocal sqs create-queue \
  --queue-name product-platform-events

echo "LocalStack resources initialized!"