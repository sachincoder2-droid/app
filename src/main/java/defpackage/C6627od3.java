package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: renamed from: od3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6627od3 extends P63 {
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6627od3(int i) {
        super(4);
        this.P = i;
    }

    @Override // defpackage.P63
    public final Object r(Object obj) {
        switch (this.P) {
            case 0:
                C4771hh1 c4771hh1C = C4771hh1.c();
                return new C3682dd3(c4771hh1C.b(), (C3933ea2) c4771hh1C.a(C3933ea2.class), new Xc3(C4771hh1.c().b(), (Qc3) obj));
            case 1:
                C4771hh1 c4771hh1C2 = C4771hh1.c();
                Context contextB = C4771hh1.c().b();
                ArrayList arrayList = new ArrayList();
                if (((C5302jg3) obj).b) {
                    C7324rE0 c7324rE0 = new C7324rE0();
                    C1953Su c1953Su = C1953Su.e;
                    ZE2.b(contextB);
                    ZE2.a().c(c1953Su);
                    C1953Su.d.contains(new B60("json"));
                    arrayList.add(c7324rE0);
                }
                return new Ag3(c4771hh1C2.b(), (C3933ea2) c4771hh1C2.a(C3933ea2.class));
            default:
                C9599zi3 c9599zi3 = (C9599zi3) obj;
                C4771hh1 c4771hh1C3 = C4771hh1.c();
                return new Ei3(c4771hh1C3.b(), (C3933ea2) c4771hh1C3.a(C3933ea2.class), new Bi3(C4771hh1.c().b(), c9599zi3), c9599zi3.a);
        }
    }
}
