<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <title>Bản đồ giao hàng - Mapbox</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="initial-scale=1,maximum-scale=1,user-scalable=no" />

        <!-- Mapbox CSS & JS -->
        <link href="https://api.mapbox.com/mapbox-gl-js/v2.15.0/mapbox-gl.css" rel="stylesheet" />
        <script src="https://api.mapbox.com/mapbox-gl-js/v2.15.0/mapbox-gl.js"></script>

        <!-- Mapbox Directions Plugin -->
        <link rel="stylesheet" href="https://api.mapbox.com/mapbox-gl-js/plugins/mapbox-gl-directions/v4.1.1/mapbox-gl-directions.css" />
        <script src="https://api.mapbox.com/mapbox-gl-js/plugins/mapbox-gl-directions/v4.1.1/mapbox-gl-directions.js"></script>

        <style>
            #map {
                width: 100%;
                height: 500px;
            }
        </style>
    </head>
    <body>

        <h2>Vị trí giao hàng (Mapbox)</h2>
        <div id="map"></div>

        <script>
            window.onload = function () {
                mapboxgl.accessToken = 'pk.eyJ1Ijoic3RhZmYxIiwiYSI6ImNtYWZndDRjNzAybGUybG44ZWYzdTlsNWQifQ.jSJjwMo8_OQszYjWAAi7iQ';

                const map = new mapboxgl.Map({
                    container: 'map',
                    style: 'mapbox://styles/mapbox/streets-v11',
                    center: [105.804817, 21.028511], // Tâm bản đồ
                    zoom: 13
                });

                const directions = new MapboxDirections({
                    accessToken: mapboxgl.accessToken,
                    unit: 'metric',
                    profile: 'mapbox/driving'
                });

                map.addControl(directions, 'top-left');

                directions.setOrigin([105.804817, 21.028511]); // Pickup
                directions.setDestination([105.847130, 21.030653]); // Delivery
            };
        </script>


    </body>
</html>
