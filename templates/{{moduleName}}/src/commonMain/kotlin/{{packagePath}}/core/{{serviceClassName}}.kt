package {{packageName}}.core

import org.spotube.plugin_interfaces.host_apis.HttpClientAPI
{{#includeNewPipe}}
import org.spotube.plugin_interfaces.host_apis.NewPipeAPI
{{/includeNewPipe}}

/** Provider client boundary. Add endpoint methods and response mapping for the selected service. */
class {{serviceClassName}}(
    val httpClientAPI: HttpClientAPI,
    {{#includeNewPipe}}val newPipeAPI: NewPipeAPI,{{/includeNewPipe}}
)
