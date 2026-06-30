# Candidate Data Transformer

## Overview
A Java-based multi-source data transformation system that merges candidate information from CSV, GitHub JSON, and Resume PDF into a unified canonical profile.

## Features
- Multi-source data ingestion (CSV, JSON, PDF)
- Resume text extraction using Apache PDFBox
- Data normalization and cleaning
- Intelligent merging with priority handling
- Confidence score based on completeness
- Provenance tracking for each field
- Dynamic JSON output generation

## Architecture
Input Sources → Parsers → Normalizer → Merger → Confidence Engine → JSON Output

## Input Formats
- recruiter.csv (structured data)
- github.json (API-like structured JSON)
- resume.pdf (unstructured text)

## Output
Unified Candidate Profile JSON with:
- Personal details
- Skills aggregation
- Source tracking
- Confidence score

## How to Run
1. Import project in IntelliJ
2. Run Main.java
3. Output generated in /output folder

## Tech Stack
- Java
- Maven
- Apache PDFBox
- Jackson JSON

## Author
Student Project - Candidate Data Transformer System