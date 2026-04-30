Configuration

Application uses application.yml:

    app:
        integration:
            url: https://api.weatherbit.io/v2.0
            key: YOUR_API_KEY

        locations:
            - city: Jastarnia
            latitude: 13.0975
            longitude: -59.6167

            - city:
            latitude: 13.0975
            longitude: -59.6167

            - city: Jastarnia
            latitude: 13.0975
            longitude: -59.6167

Running the Application:

1. Build -> mvn clean install
2. Run -> mvn spring-boot:run

API Usage:

GET /api/v1/weather?date=2026-05-01