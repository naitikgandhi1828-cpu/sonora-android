package com.sonora.player.audio;

/* loaded from: classes.dex */
public enum AudioFileDoctor$Kind {
    mp3("an MP3 file", true, "mp3"),
    mp4("an M4A file", true, "m4a", "m4b", "mp4", "aac", "3gp"),
    flac("a FLAC file", true, "flac"),
    wav("a WAV file", true, "wav", "wave"),
    adts("an AAC file", true, "aac"),
    oggOrOpus("an Ogg (Vorbis or Opus) file", true, "ogg", "oga", "opus"),
    webm("a WebM file", true, "webm", "mka", "mkv"),
    aiff("an AIFF file", false, "aif", "aiff", "aifc"),
    caf("a Core Audio (CAF) file", false, "caf"),
    wma("a Windows Media (WMA) file", false, "wma", "asf"),
    monkeysAudio("a Monkey's Audio (APE) file", false, "ape"),
    wavPack("a WavPack file", false, "wv"),
    dsd("a DSD file", false, "dsf", "dff"),
    musepack("a Musepack file", false, "mpc"),
    trueAudio("a True Audio (TTA) file", false, "tta"),
    tak("a TAK file", false, "tak"),
    unknown("a different kind of file", true, new String[0]);

    public final boolean androidCanPlay;
    public final String displayName;
    public final String[] fileExtensions;

    AudioFileDoctor$Kind(String str, boolean z, String... strArr) {
        this.displayName = str;
        this.androidCanPlay = z;
        this.fileExtensions = strArr;
    }
}
