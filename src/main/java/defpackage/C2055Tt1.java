package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: Tt1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2055Tt1 extends AbstractC6565oP0 {
    public final String c;
    public final String d = "meta-llama/llama-3.3-70b-instruct";
    public final String e = "https://openrouter.ai/api/v1/chat/completions";
    public final Map f = PU0.g(new C5911ly1("HTTP-Referer", "https://getmaya.online"), new C5911ly1("X-Title", "Maya Android"));

    public C2055Tt1(String str) {
        this.c = str;
    }

    @Override // defpackage.AbstractC6565oP0
    public final String c() {
        return this.c;
    }

    @Override // defpackage.AbstractC6565oP0
    public final String d() {
        return this.e;
    }

    @Override // defpackage.AbstractC6565oP0
    public final Map e() {
        return this.f;
    }

    @Override // defpackage.AbstractC6565oP0
    public final String g() {
        return this.d;
    }
}
