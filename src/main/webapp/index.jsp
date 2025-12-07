<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="MyPackage.HourlyForecast" %>
<%@ page import="MyPackage.DailyForecast" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Weather App</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css"/>
    
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: "Segoe UI", sans-serif;
        }

        body {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            background: linear-gradient(135deg, #1e3c72, #2a5298);
            padding: 20px;
        }

        .container {
            width: 100%;
            max-width: 500px;
            background: #fff;
            border-radius: 20px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.3);
            overflow: hidden;
        }

        /* Search Box */
        .search-box {
            background: linear-gradient(135deg, #667eea, #764ba2);
            padding: 25px;
        }

        .search-box form {
            display: flex;
            gap: 10px;
        }

        .search-box input {
            flex: 1;
            padding: 12px 20px;
            border: none;
            border-radius: 25px;
            font-size: 16px;
            outline: none;
        }

        .search-box button {
            width: 45px;
            height: 45px;
            border: none;
            border-radius: 50%;
            background: rgba(255,255,255,0.2);
            color: white;
            cursor: pointer;
            font-size: 16px;
        }

        .search-box button:hover {
            background: rgba(255,255,255,0.4);
        }

        /* Tabs */
        .tabs {
            display: flex;
            background: #f5f5f5;
            border-bottom: 1px solid #ddd;
        }

        .tab {
            flex: 1;
            padding: 15px;
            border: none;
            background: none;
            cursor: pointer;
            font-size: 14px;
            color: #666;
            transition: 0.3s;
        }

        .tab:hover {
            background: #eee;
        }

        .tab.active {
            background: #fff;
            color: #667eea;
            font-weight: bold;
            border-bottom: 3px solid #667eea;
        }

        /* Tab Content */
        .tab-content {
            display: none;
            padding: 20px;
        }

        .tab-content.active {
            display: block;
        }

        /* Current Weather */
        .current-weather {
            text-align: center;
            padding: 20px 0;
        }

        .weather-icon img {
            width: 100px;
        }

        .temperature {
            font-size: 60px;
            font-weight: bold;
            color: #333;
        }

        .temperature span {
            font-size: 30px;
            color: #999;
        }

        .city-name {
            font-size: 24px;
            color: #333;
            margin: 10px 0;
        }

        .description {
            color: #666;
            text-transform: capitalize;
        }

        .date {
            color: #999;
            font-size: 14px;
            margin-top: 5px;
        }

        /* Weather Details Grid */
        .details-grid {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 15px;
            margin-top: 25px;
            padding-top: 25px;
            border-top: 1px solid #eee;
        }

        .detail-box {
            text-align: center;
            padding: 15px;
            background: #f9f9f9;
            border-radius: 10px;
        }

        .detail-box i {
            font-size: 24px;
            color: #667eea;
            margin-bottom: 8px;
        }

        .detail-box .label {
            font-size: 12px;
            color: #999;
        }

        .detail-box .value {
            font-size: 18px;
            font-weight: bold;
            color: #333;
        }

        /* Hourly Forecast */
        .hourly-scroll {
            display: flex;
            gap: 15px;
            overflow-x: auto;
            padding: 10px 0;
        }

        .hourly-card {
            min-width: 80px;
            text-align: center;
            padding: 15px 10px;
            background: linear-gradient(135deg, #667eea, #764ba2);
            border-radius: 15px;
            color: white;
        }

        .hourly-card img {
            width: 40px;
            margin: 8px 0;
        }

        .hourly-card .time {
            font-size: 12px;
        }

        .hourly-card .temp {
            font-size: 18px;
            font-weight: bold;
        }

        /* Daily Forecast */
        .daily-list {
            display: flex;
            flex-direction: column;
            gap: 10px;
        }

        .daily-card {
            display: flex;
            align-items: center;
            padding: 15px;
            background: #f9f9f9;
            border-radius: 10px;
        }

        .daily-card .day {
            width: 80px;
            font-weight: bold;
        }

        .daily-card img {
            width: 40px;
            margin: 0 15px;
        }

        .daily-card .desc {
            flex: 1;
            color: #666;
            text-transform: capitalize;
        }

        .daily-card .temps {
            text-align: right;
        }

        .daily-card .high {
            font-weight: bold;
            color: #333;
        }

        .daily-card .low {
            color: #999;
        }

        /* Error Message */
        .error {
            background: #ffe6e6;
            color: #cc0000;
            padding: 15px;
            text-align: center;
            border-radius: 10px;
            margin: 20px;
        }

        /* Initial Message */
        .initial-msg {
            text-align: center;
            padding: 50px 20px;
            color: #999;
        }

        .initial-msg i {
            font-size: 50px;
            margin-bottom: 15px;
        }
    </style>
</head>

<body>

<div class="container">
    
    <!-- Search Box -->
    <div class="search-box">
        <form action="MyServlet" method="post">
            <input type="text" name="city" placeholder="Enter city name..." 
                   value="${city}" required>
            <button type="submit">
                <i class="fas fa-search"></i>
            </button>
        </form>
    </div>

    <!-- Error Message -->
    <% if(request.getAttribute("error") != null) { %>
        <div class="error">
            <i class="fas fa-exclamation-circle"></i> ${error}
        </div>
    <% } %>

    <!-- Show content only if city data exists -->
    <% if(request.getAttribute("city") != null && request.getAttribute("error") == null) { %>
    
    <!-- Tabs -->
    <div class="tabs">
        <button class="tab active" onclick="showTab('current')">
            <i class="fas fa-sun"></i> Current
        </button>
        <button class="tab" onclick="showTab('hourly')">
            <i class="fas fa-clock"></i> Hourly
        </button>
        <button class="tab" onclick="showTab('daily')">
            <i class="fas fa-calendar"></i> 5-Day
        </button>
    </div>

    <!-- Current Weather Tab -->
    <div id="current" class="tab-content active">
        <div class="current-weather">
            
            <div class="weather-icon">
                <img src="${iconUrl}" alt="Weather Icon">
            </div>
            
            <div class="temperature">${temperature}<span>°C</span></div>
            
            <div class="city-name">${city}, ${country}</div>
            <div class="description">${description}</div>
            <div class="date">${date}</div>

            <!-- Weather Details -->
            <div class="details-grid">
                <div class="detail-box">
                    <i class="fas fa-droplet"></i>
                    <div class="label">Humidity</div>
                    <div class="value">${humidity}%</div>
                </div>
                <div class="detail-box">
                    <i class="fas fa-wind"></i>
                    <div class="label">Wind Speed</div>
                    <div class="value">${windSpeed} km/h</div>
                </div>
                <div class="detail-box">
                    <i class="fas fa-eye"></i>
                    <div class="label">Visibility</div>
                    <div class="value">${visibility} km</div>
                </div>
                <div class="detail-box">
                    <i class="fas fa-gauge"></i>
                    <div class="label">Pressure</div>
                    <div class="value">${pressure} hPa</div>
                </div>
            </div>
        </div>
    </div>

    <!-- Hourly Forecast Tab -->
    <div id="hourly" class="tab-content">
        <h3 style="margin-bottom:15px;">Today's Hourly Forecast</h3>
        <div class="hourly-scroll">
            <%
                List<HourlyForecast> hourlyList = (List<HourlyForecast>) request.getAttribute("hourlyForecast");
                if(hourlyList != null) {
                    for(int i = 0; i < Math.min(8, hourlyList.size()); i++) {
                        HourlyForecast hf = hourlyList.get(i);
            %>
                <div class="hourly-card">
                    <div class="time"><%= hf.getTime() %></div>
                    <img src="<%= hf.getIconUrl() %>" alt="icon">
                    <div class="temp"><%= hf.getTemperature() %>°</div>
                </div>
            <%
                    }
                }
            %>
        </div>
    </div>

    <!-- 5-Day Forecast Tab -->
    <div id="daily" class="tab-content">
        <h3 style="margin-bottom:15px;">5-Day Forecast</h3>
        <div class="daily-list">
            <%
                List<DailyForecast> dailyList = (List<DailyForecast>) request.getAttribute("dailyForecast");
                if(dailyList != null) {
                    for(DailyForecast df : dailyList) {
            %>
                <div class="daily-card">
                    <div class="day"><%= df.getDayName() %></div>
                    <img src="<%= df.getIconUrl() %>" alt="icon">
                    <div class="desc"><%= df.getDescription() %></div>
                    <div class="temps">
                        <span class="high"><%= df.getTempMax() %>°</span> / 
                        <span class="low"><%= df.getTempMin() %>°</span>
                    </div>
                </div>
            <%
                    }
                }
            %>
        </div>
    </div>

    <% } else if(request.getAttribute("error") == null) { %>
    <!-- Initial State - No Search Yet -->
    <div class="initial-msg">
        <i class="fas fa-cloud-sun"></i>
        <p>Enter a city name to get weather</p>
    </div>
    <% } %>

</div>

<script>
    // Simple Tab Switching Function
    function showTab(tabId) {
        // Hide all tab contents
        document.querySelectorAll('.tab-content').forEach(function(content) {
            content.classList.remove('active');
        });
        
        // Remove active from all tabs
        document.querySelectorAll('.tab').forEach(function(tab) {
            tab.classList.remove('active');
        });
        
        // Show selected tab content
        document.getElementById(tabId).classList.add('active');
        
        // Add active to clicked tab
        event.target.closest('.tab').classList.add('active');
    }
</script>

</body>
</html>