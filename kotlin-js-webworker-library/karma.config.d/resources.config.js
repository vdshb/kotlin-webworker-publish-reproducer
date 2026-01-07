config.files.push({ pattern: 'kotlin/*', served: true, watched: false, included: false });
config.proxies['/'] = "/base/kotlin/";