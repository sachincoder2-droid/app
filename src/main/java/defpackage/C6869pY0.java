package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: pY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C6869pY0 {
    public final Matcher a;
    public final CharSequence b;
    public final C6601oY0 c = new C6601oY0(this, 0);
    public C6333nY0 d;

    public C6869pY0(Matcher matcher, CharSequence charSequence) {
        this.a = matcher;
        this.b = charSequence;
    }

    public final List a() {
        if (this.d == null) {
            this.d = new C6333nY0(this);
        }
        return this.d;
    }

    public final ZB0 b() {
        Matcher matcher = this.a;
        return AbstractC9316yf3.o(matcher.start(), matcher.end());
    }

    public final C6869pY0 c() {
        Matcher matcher = this.a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (iEnd <= charSequence.length()) {
            return AbstractC3697dg3.a(matcher.pattern().matcher(charSequence), iEnd, charSequence);
        }
        return null;
    }
}
