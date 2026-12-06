package {{packageName}}.core

import org.spotube.plugin_interfaces.host_apis.HttpClientAPI
import org.spotube.plugin_interfaces.host_apis.WebSocketAPI
{{#includeNewPipe}}
import org.spotube.plugin_interfaces.host_apis.NewPipeAPI
{{/includeNewPipe}}

/** Provider client boundary. Add endpoint methods and response mapping for the selected service. */
class {{serviceClassName}}(
    val httpClientAPI: HttpClientAPI,
    val webSocketAPI: WebSocketAPI? = null,
    {{#includeNewPipe}}val newPipeAPI: NewPipeAPI,{{/includeNewPipe}}
)
