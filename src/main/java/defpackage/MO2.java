package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum MO2 {
    SENT_VOICE_NOTE("sent_voice", true, true),
    SENT_AS_AUDIO_FILE("sent_audio_file", true, true),
    SENT_UNVERIFIED("sent_unverified", true, true),
    SENT_UNSURE("sent_unsure", false, true),
    NOT_SENT("not_sent", false, false),
    NO_VOICE("no_voice", false, false),
    ENCODER_UNAVAILABLE("no_encoder", false, false),
    RENDER_FAILED("render_failed", false, false);

    public final String O;
    public final boolean P;
    public final boolean Q;

    MO2(String str, boolean z, boolean z2) {
        this.O = str;
        this.P = z;
        this.Q = z2;
    }
}
