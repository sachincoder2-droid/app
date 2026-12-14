package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: eN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3880eN1 implements InterfaceC8896x60 {
    public static final HashMap R;
    public final InterfaceC8896x60 O;
    public final InterfaceC1449Ny P;
    public final KA Q;

    static {
        HashMap map = new HashMap();
        R = map;
        map.put(1, C6129mm.h);
        map.put(8, C6129mm.f);
        map.put(6, C6129mm.e);
        map.put(5, C6129mm.d);
        map.put(4, C6129mm.c);
        map.put(0, C6129mm.g);
    }

    public C3880eN1(NY ny, InterfaceC1449Ny interfaceC1449Ny, KA ka) {
        this.O = ny;
        this.P = interfaceC1449Ny;
        this.Q = ka;
    }

    @Override // defpackage.InterfaceC8896x60
    public final InterfaceC9164y60 j(int i) {
        if (o(i)) {
            return this.O.j(i);
        }
        return null;
    }

    @Override // defpackage.InterfaceC8896x60
    public final boolean o(int i) {
        if (this.O.o(i)) {
            C6129mm c6129mm = (C6129mm) R.get(Integer.valueOf(i));
            if (c6129mm != null) {
                for (InterfaceC6551oL2 interfaceC6551oL2 : this.Q.e(InterfaceC6551oL2.class)) {
                    if (interfaceC6551oL2 == null || !interfaceC6551oL2.a(this.P, c6129mm) || interfaceC6551oL2.b()) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
