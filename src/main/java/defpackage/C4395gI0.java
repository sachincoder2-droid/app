package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: gI0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4395gI0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Set Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4395gI0(Set set, int i) {
        super(1);
        this.P = i;
        this.Q = set;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(this.Q.contains(((C3859eI0) obj).b));
            case 1:
                return Boolean.valueOf(this.Q.contains(Long.valueOf(((C3952ee1) obj).a)));
            case 2:
                return Boolean.valueOf(this.Q.contains(Long.valueOf(((C3952ee1) obj).a)));
            case 3:
                YC yc = (YC) obj;
                Locale locale = Locale.ROOT;
                String str = yc.a;
                return "- " + str + (this.Q.contains(str.toLowerCase(locale)) ? " [installed]" : "") + ": " + yc.b;
            case 4:
                return Boolean.valueOf(!this.Q.contains((String) obj));
            default:
                return Boolean.valueOf(!this.Q.contains(((DC2) obj).a));
        }
    }
}
