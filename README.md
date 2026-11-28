

# Java Gold Price Tracker

A lightweight Java console application that fetches real-time gold market prices via a REST API and displays structured price metrics directly in the terminal.

## Features
- Fetches live gold price data (`XAU`) over HTTP.
- Parses JSON responses cleanly into Java objects using **Jackson** (`ObjectMapper`).
- Displays key market metrics:
    - Metal & Currency
    - Current Ounce Price
    - Daily Low Price
    - Daily High Price

## Tech Stack
- **Language:** Java (17+)
- **HTTP Client:** `java.net.http.HttpClient`
- **JSON Processing:** Jackson Databind (`ObjectMapper`)

## Sample Output
```text
==========================================
Metal             : XAU
Currency          : USD
Current Price     : 2650.45
Daily Low Price   : 2638.10
Daily High Price  : 2655.80
==========================================
```
## Environment Variables

This application reads the GoldAPI key from an environment variable rather than hardcoding secrets in the source code.

| Variable | Required | Description |
| :--- | :---: | :--- |
| `GOLD_API_KEY` | Yes | Your personal API key from GoldAPI (`goldapi.io`). |

### Setting `GOLD_API_KEY`

#### Windows (Command Prompt)
```cmd
set GOLD_API_KEY=your_api_key_here
```