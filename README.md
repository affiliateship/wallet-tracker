
# Wallet Tracker

- Add/Remove bitcoin addresses
- Synchronize bitcoin wallet transactions for the addresses
- Retrieve the current balances and transactions for each bitcoin address




## Run Locally

Clone the project

```bash
  git clone https://github.com/affiliateship/wallet-tracker
```

Go to the project directory

```bash
  cd wallet-tracker
```

Run services. You need docker to run project.

```bash
  docker compose up
```

Swagger UI
```
http://localhost:8089/backend/swagger-ui/index.html
```

Kafka UI
```
http://localhost:8080/ui/clusters/kafka/all-topics
```

## Documentation

Requirements:
- Add/Remove bitcoin addresses
- Synchronize bitcoin wallet transactions for the addresses
- Retrieve the current balances and transactions for each bitcoin address

The focus of the project is to primarily show off my design of the backend. I wanted to create a service to persist wallet addresses and provide APIs that can used by clients.

What I focused on:
- APIs to add, get, and delete wallet addresses
- A database to persist addresses and transactions
- A background job to synchronize transactions
- Integrate kafka to scale out the synchronization process
- Some simple controller test

Stuff I could have added with more time:
- More validation for requests
- More unit tests / integration tests
- A cool user interface
- More error handling and logging



## API Reference

#### Get all wallets
```http
  GET /api/v1/wallets
```

#### Get wallet by address
```http
  GET /api/v1/wallets/{address}
```

| Path      | Type     | Description                |
| :-------- | :------- | :------------------------- |
| `address` | `string` | **Required**. Wallet address |

#### Add address

```http
  POST /api/v1/wallets
```

| Parameter | Type     | Description                       |
| :-------- | :------- | :-------------------------------- |
| `address`      | `string` | **Required**. Address of wallet to add |

#### Delete wallet by address
```http
  DELETE /api/v1/wallets/{address}
```

| Path          | Type     | Description                |
| :--------     | :------- | :------------------------- |
| `address`     | `string` | **Required**. Wallet address |


## Database Reference

### Wallet
| Column | Type |
|---|---|
|id     | uuid|
|address |VARCHAR(100) NOT NULL|
|balance |bigint|
|received| bigint|
|sent|bigint|
|number_of_transactions| bigint|
|last_sync | timestamp|
|sync_status | VARCHAR(50)|
|created_at | timestamp NOT NULL|

### Transaction
| Column | Type |
|---|---|
|transaction_id     | uuid|
|wallet_address |VARCHAR(100) NOT NULL|
|hash |VARCHAR(100) NOT NULL|
|created_at | timestamp NOT NULL|
