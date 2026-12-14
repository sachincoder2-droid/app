package defpackage;

import java.util.Date;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class AE0 implements InterfaceC4343g60 {
    public static final C9200yE0 T;
    public static final C9200yE0 U;
    public final HashMap O;
    public final HashMap P;
    public final C8932xE0 Q;
    public boolean R;
    public static final C8932xE0 S = new C8932xE0(0);
    public static final C9468zE0 V = new C9468zE0();

    /* JADX WARN: Type inference failed for: r0v1, types: [yE0] */
    /* JADX WARN: Type inference failed for: r0v2, types: [yE0] */
    static {
        final int i = 0;
        T = new PJ2() { // from class: yE0
            @Override // defpackage.InterfaceC3540d60
            public final void a(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((QJ2) obj2).b((String) obj);
                        break;
                    default:
                        ((QJ2) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        U = new PJ2() { // from class: yE0
            @Override // defpackage.InterfaceC3540d60
            public final void a(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((QJ2) obj2).b((String) obj);
                        break;
                    default:
                        ((QJ2) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public AE0() {
        HashMap map = new HashMap();
        this.O = map;
        HashMap map2 = new HashMap();
        this.P = map2;
        this.Q = S;
        this.R = false;
        map2.put(String.class, T);
        map.remove(String.class);
        map2.put(Boolean.class, U);
        map.remove(Boolean.class);
        map2.put(Date.class, V);
        map.remove(Date.class);
    }

    @Override // defpackage.InterfaceC4343g60
    public final InterfaceC4343g60 b(Class cls, InterfaceC8554vp1 interfaceC8554vp1) {
        this.O.put(cls, interfaceC8554vp1);
        this.P.remove(cls);
        return this;
    }
}
