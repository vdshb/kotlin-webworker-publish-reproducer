if (config.devServer != null) {
    config.devServer.historyApiFallback = true; // SPA dev-mode. Make webpack-dev-server return index.html for every 404.
//    config.devServer.open = false; // Switch OFF opening browser every build.
    config.devServer.port = 8083;  // Change webpack-dev-server port.
}
