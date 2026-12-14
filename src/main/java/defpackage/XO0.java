package defpackage;

import androidx.security.crypto.MasterKey;

/* JADX INFO: loaded from: classes.dex */
public enum XO0 {
    FAST("models/gemini-3.1-flash-live-preview", false, null, 20000, true, null, false, false, 3968),
    CONVERSATION("models/gemini-2.5-flash-native-audio-preview-12-2025", true, 0, 30000, false, WO0.a, true, false, 3712),
    LIVE_38("models/gemini-3.8-live", false, null, 20000, true, null, false, true, 448);

    public final String O;
    public final boolean P;
    public final Integer Q;
    public final long R;
    public final boolean S;
    public final WO0 T;
    public final String U;
    public final boolean V;
    public final boolean W;
    public final boolean X;
    public final boolean Y;

    XO0(String str, boolean z, Integer num, long j, boolean z2, WO0 wo0, boolean z3, boolean z4, int i) {
        WO0 wo1 = (i & 64) != 0 ? null : wo0;
        boolean z5 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z3;
        boolean z6 = (i & 512) != 0;
        boolean z7 = (i & 1024) != 0;
        boolean z8 = (i & 2048) == 0 ? z4 : false;
        this.O = str;
        this.P = z;
        this.Q = num;
        this.R = j;
        this.S = z2;
        this.T = wo1;
        this.U = null;
        this.V = z5;
        this.W = z6;
        this.X = z7;
        this.Y = z8;
    }

    public final boolean a() {
        return this == CONVERSATION;
    }
}
