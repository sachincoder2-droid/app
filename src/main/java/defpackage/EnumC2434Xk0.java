package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Xk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2434Xk0 {
    S("normal", null, AbstractC6820pM.i("normal", "neutral")),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("khush", "[happy]", AbstractC6820pM.i("khush", "happy")),
    T("cute", "[playful, softly]", AbstractC6820pM.i("cute", "shy")),
    U("pyaar", "[softly, lovingly]", AbstractC6820pM.i("pyaar", "love")),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("udaas", "[sad]", AbstractC6820pM.i("udaas", "sad")),
    V("rona", "[crying]", AbstractC6820pM.i("rona", "sad")),
    W("khushi_ke_aansu", "[happy tears]", AbstractC6820pM.i("khushi_ke_aansu", "love")),
    X("naraz", "[sulking, let down]", AbstractC6820pM.i("naraz", "sulk", "sad")),
    Y("gussa", "[mad]", AbstractC6820pM.i("gussa", "angry")),
    Z("jhagda", "[mad, snappy]", AbstractC6820pM.i("jhagda", "gussa", "angry")),
    a0("daantna", "[shouts, mad]", AbstractC6820pM.i("daantna", "gussa", "angry")),
    /* JADX INFO: Fake field, exist only in values array */
    EF13("phusphus", "[whispers]", AbstractC6820pM.i("phusphus", "whisper")),
    b0("masti", "[playful]", AbstractC6820pM.i("masti", "tease")),
    c0("naram", "[softly]", AbstractC6820pM.i("naram", "calm"));

    public static final C6536oI R = new C6536oI(29);
    public final String O;
    public final List P;
    public final String Q;

    EnumC2434Xk0(String str, String str2, List list) {
        this.O = str;
        this.P = list;
        this.Q = str2;
    }
}
