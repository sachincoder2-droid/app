package defpackage;

import android.content.Context;
import java.util.Map;

/* JADX INFO: renamed from: z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9406z1 implements InterfaceC7258r00 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C9406z1(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // defpackage.InterfaceC7258r00
    public final void a() {
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (this.a) {
            case 0:
                ((InterfaceC0035Ai0) obj).a();
                ((InterfaceC6289nN0) obj3).f().f((InterfaceC5485kN0) obj2);
                break;
            case 1:
                ((C2628Zg2) obj).remove(obj3);
                ((C5819ld) obj2).d.g(obj3);
                break;
            case 2:
                C1192Ll1 c1192Ll1 = (C1192Ll1) obj3;
                ((VZ) obj).b().b(c1192Ll1);
                ((C2628Zg2) obj2).remove(c1192Ll1);
                break;
            case 3:
                JX1 jx1 = (JX1) obj3;
                Map map = jx1.a;
                IX1 ix1 = (IX1) obj;
                if (ix1.b) {
                    Map mapC = ix1.c.c();
                    boolean zIsEmpty = mapC.isEmpty();
                    Object obj4 = ix1.a;
                    if (zIsEmpty) {
                        map.remove(obj4);
                    } else {
                        map.put(obj4, mapC);
                    }
                }
                jx1.b.remove(obj2);
                break;
            default:
                ((InterfaceC6289nN0) obj3).f().f((InterfaceC5485kN0) obj2);
                C2276Vw2 c2276Vw2 = C2276Vw2.a;
                C2276Vw2.o((Context) obj, false);
                break;
        }
    }

    public C9406z1(InterfaceC6289nN0 interfaceC6289nN0, C1625Pq c1625Pq, Context context) {
        this.a = 4;
        this.c = interfaceC6289nN0;
        this.d = c1625Pq;
        this.b = context;
    }
}
