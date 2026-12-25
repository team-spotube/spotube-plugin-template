package {{packageName}}.plugin_apis.lyrics

import org.spotube.plugin_interfaces.plugin_apis.lyrics.LyricsAPI
import org.spotube.plugin_interfaces.plugin_apis.lyrics.LyricsResponse
import org.spotube.plugin_interfaces.plugin_apis.metadata.track.MetadataTrack

class RealLyricsAPI : LyricsAPI {
    override suspend fun getLyrics(track: MetadataTrack): LyricsResponse? =
        // Use LrcParser.parse(...) for plain or enhanced (word-timed) LRC strings.
        // Optional API 0.3.0 fields on LyricsLine (syllables, backgroundSyllables, oppositeAligned,
        // romanizedText) and LyricsResponse (songwriters, attribution) enable animated lyrics and credits.
        TODO("Fetch and map lyrics for the supplied track")
}
