<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <title>Thêm đơn hàng mới (Mapbox + Bootstrap)</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">

        <!-- Bootstrap 5 CSS -->
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>

        <!-- Mapbox CSS -->
        <link href="https://api.mapbox.com/mapbox-gl-js/v2.15.0/mapbox-gl.css" rel="stylesheet" />
        <link href="https://api.mapbox.com/mapbox-gl-js/plugins/mapbox-gl-geocoder/v4.7.2/mapbox-gl-geocoder.css" rel="stylesheet" />
        <link href="https://api.mapbox.com/mapbox-gl-js/plugins/mapbox-gl-directions/v4.1.1/mapbox-gl-directions.css" rel="stylesheet" />

        <!-- Custom styles -->
        <style>
            #map {
                height: 500px;
                margin-bottom: 20px;
            }
            .geocoder {
                min-width: 100%;
                margin-bottom: 15px;
            }
        </style>
    </head>
    <body class="bg-light">

        <div class="container mt-5">
            <div class="card shadow">
                <div class="card-body">
                    <h3 class="card-title mb-4 text-primary">Thêm đơn hàng mới (Mapbox)</h3>

                    <form action="add-order" method="post">
                        <div class="mb-3">
                            <label class="form-label">Địa chỉ lấy hàng:</label>
                            <div id="pickup-geocoder" class="geocoder"></div>
                            <input type="hidden" name="pickupLat" id="pickupLat" />
                            <input type="hidden" name="pickupLng" id="pickupLng" />
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Địa chỉ giao hàng:</label>
                            <div id="delivery-geocoder" class="geocoder"></div>
                            <input type="hidden" name="deliveryLat" id="deliveryLat" />
                            <input type="hidden" name="deliveryLng" id="deliveryLng" />
                        </div>

                        <div id="map" class="rounded"></div>

                        <button type="submit" class="btn btn-success">Tạo đơn hàng</button>
                    </form>
                </div>
            </div>
        </div>

        <!-- Bootstrap JS (optional for dropdowns etc.) -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

        <!-- Mapbox JS -->
        <script src="https://api.mapbox.com/mapbox-gl-js/v2.15.0/mapbox-gl.js"></script>
        <script src="https://api.mapbox.com/mapbox-gl-js/plugins/mapbox-gl-geocoder/v4.7.2/mapbox-gl-geocoder.min.js"></script>
        <script src="https://api.mapbox.com/mapbox-gl-js/plugins/mapbox-gl-directions/v4.1.1/mapbox-gl-directions.js"></script>

        <script>
            mapboxgl.accessToken = 'pk.eyJ1Ijoic3RhZmYxIiwiYSI6ImNtYWZndDRjNzAybGUybG44ZWYzdTlsNWQifQ.jSJjwMo8_OQszYjWAAi7iQ';

            const map = new mapboxgl.Map({
                container: 'map',
                style: 'mapbox://styles/mapbox/streets-v11',
                center: [105.804817, 21.028511], // Hà Nội
                zoom: 13
            });

            const directions = new MapboxDirections({
                accessToken: mapboxgl.accessToken,
                unit: 'metric',
                profile: 'mapbox/driving',
                interactive: false
            });
            map.addControl(directions, 'top-left');

            const pickupGeocoder = new MapboxGeocoder({
                accessToken: mapboxgl.accessToken,
                placeholder: 'Nhập địa chỉ lấy hàng...',
                mapboxgl: mapboxgl
            });
            document.getElementById('pickup-geocoder').appendChild(pickupGeocoder.onAdd(map));

            const deliveryGeocoder = new MapboxGeocoder({
                accessToken: mapboxgl.accessToken,
                placeholder: 'Nhập địa chỉ giao hàng...',
                mapboxgl: mapboxgl
            });
            document.getElementById('delivery-geocoder').appendChild(deliveryGeocoder.onAdd(map));

            let pickupCoords = null;
            let deliveryCoords = null;

            pickupGeocoder.on('result', function (e) {
                pickupCoords = e.result.geometry.coordinates;
                document.getElementById('pickupLat').value = pickupCoords[1];
                document.getElementById('pickupLng').value = pickupCoords[0];
                updateRoute();
            });

            deliveryGeocoder.on('result', function (e) {
                deliveryCoords = e.result.geometry.coordinates;
                document.getElementById('deliveryLat').value = deliveryCoords[1];
                document.getElementById('deliveryLng').value = deliveryCoords[0];
                updateRoute();
            });

            function updateRoute() {
                if (pickupCoords && deliveryCoords) {
                    directions.setOrigin(pickupCoords);
                    directions.setDestination(deliveryCoords);
                }
            }
        </script>
    </body>
</html>
