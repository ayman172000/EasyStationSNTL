cd easyStationBack
docker build -t easy_station_back:latest .
cd ../easy-stationFront
docker build -t easy_station_front:latest .
cd ..
