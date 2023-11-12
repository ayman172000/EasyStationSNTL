mkdir "%USERPROFILE%\configurationEasyStation"
move  configurationEasyStation %USERPROFILE%
cd easyStationBack
docker build -t easy_station_back:latest .
cd ConfService
docker build -t confservice:latest .
cd ../easy-stationFront
docker build -t easy_station_front:latest .
