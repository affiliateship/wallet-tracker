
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

Wallet Address to use in request
```
3E8ociqZa9mZUSwGdSmAEMAoAxBK3FNDcd
```
```
bc1q0sg9rdst255gtldsmcf8rk0764avqy2h2ksqs5
```

## Documentation

Requirements:
- Add/Remove bitcoin addresses
- Synchronize bitcoin wallet transactions for the addresses
- Retrieve the current balances and transactions for each bitcoin address

The focus of the project is to primarily show off my design of the backend. 
I wanted to create a service to persist wallet addresses and transaction and provide APIs that can used by clients.
The GET API will return information about the wallet's balance and recent transactions. I didn't want to focus the design
on loading all the transactions. I had to deal with rate limiting issue, so I focused on syncing new transactions.
The scheduler will run every minute to publish wallets that are ready to be synchronized.
The wallet has a syncStatus that will have a value of READY or SYNCING. READY means it can be
picked for processing. SYNCING means it is being processed and should not be picked up by the scheduler.
I integrated kafka to handle the load of the traffic as the number of wallets increases. The address will be published
and consumed in the background. The consumer will get the recent transactions for the wallet and store it in the database.
The hash is checked to prevent duplicate blocks. The transaction table is simple because I
didn't want to focus on the data but more primarily retrieving transaction. In a real world scenario, the table should be extensive.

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
