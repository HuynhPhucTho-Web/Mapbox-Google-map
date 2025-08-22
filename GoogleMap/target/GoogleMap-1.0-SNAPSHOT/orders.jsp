<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Order" %>
<%@ page import="model.PickupLocation" %>
<%@ page import="model.DeliveryLocation" %>
<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
%>

<html>
    <head>
        <title>Danh sách đơn hàng</title>
    </head>
    <body>
        <h2>Danh sách đơn hàng</h2>
        <table border="1">
            <tr>
                <th>Mã đơn</th>
                <th>Nơi lấy hàng</th>
                <th>Nơi giao hàng</th>
            </tr>
            <c:forEach var="o" items="${orders}">
                <tr>
                    <td><a href="order-map?id=${o.orderId}">${o.orderId}</a></td>
                    <td>${o.pickupLocation.name} - ${o.pickupLocation.address}</td>
                    <td>${o.deliveryLocation.recipientName} - ${o.deliveryLocation.address}</td>
                </tr>
            </c:forEach>

        </table>
    </body>
    <script>
        function showRoute(startLat, startLng, endLat, endLng) {
            fetch(`route?startLat=${startLat}&startLng=${startLng}&endLat=${endLat}&endLng=${endLng}`)
                    .then(response => response.json())
                    .then(data => {
                        const coordinates = data.routes[0].geometry.coordinates;
                        const line = {
                            type: "Feature",
                            geometry: {
                                type: "LineString",
                                coordinates: coordinates
                            }
                        };

                        // vẽ line trên bản đồ
                        if (map.getSource('route')) {
                            map.getSource('route').setData(line);
                        } else {
                            map.addSource('route', {
                                type: 'geojson',
                                data: line
                            });

                            map.addLayer({
                                id: 'route',
                                type: 'line',
                                source: 'route',
                                layout: {'line-cap': 'round', 'line-join': 'round'},
                                paint: {
                                    'line-color': '#3b9ddd',
                                    'line-width': 5
                                }
                            });
                        }
                    });
        }
    </script>

</html>
