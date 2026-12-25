package {{packageName}}.audio

import org.spotube.plugin_interfaces.host_apis.CryptoAPI
import org.spotube.plugin_interfaces.plugin_apis.audio.AudioAPI
import org.spotube.plugin_interfaces.plugin_apis.audio.AudioFormat
import org.spotube.plugin_interfaces.plugin_apis.audio.AudioSource
import org.spotube.plugin_interfaces.plugin_apis.metadata.track.MetadataTrack
import {{packageName}}.core.{{serviceClassName}}

class RealAudioAPI(
    private val service: {{serviceClassName}},
    private val crypto: CryptoAPI,
) : AudioAPI {
    override val supportedQualities: List<AudioFormat> =
        TODO("Declare the audio formats supported by this provider")

    override suspend fun getStreamsByTrack(track: MetadataTrack): List<AudioSource> =
        TODO("Resolve provider audio sources for a Spotube track")

    override suspend fun getStreamsOfAudioSource(source: AudioSource.Basic): List<AudioSource.Streamed> =
        TODO("Resolve playable streams for a provider audio source")

    override suspend fun search(query: String): List<AudioSource> =
        TODO("Search provider audio sources for manual alternative track matching, or return emptyList()")
}
