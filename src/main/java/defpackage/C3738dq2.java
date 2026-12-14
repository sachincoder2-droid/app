package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: dq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3738dq2 extends AbstractC2902ai1 implements GY, CJ1 {
    public Object b0;
    public Object c0;
    public Object[] d0;
    public InterfaceC0555Fi0 e0;
    public C2020Tk2 f0;
    public C7613sJ1 j0;
    public C7613sJ1 g0 = AbstractC2456Xp2.a;
    public final C8266uk1 h0 = new C8266uk1(new C3204bq2[16]);
    public final C8266uk1 i0 = new C8266uk1(new C3204bq2[16]);
    public long k0 = 0;

    public C3738dq2(Object obj, Object obj2, Object[] objArr, InterfaceC0555Fi0 interfaceC0555Fi0) {
        this.b0 = obj;
        this.c0 = obj2;
        this.d0 = objArr;
        this.e0 = interfaceC0555Fi0;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        S0();
    }

    @Override // defpackage.CJ1
    public final void L(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1, long j) {
        this.k0 = j;
        if (enumC7881tJ1 == EnumC7881tJ1.O) {
            this.g0 = c7613sJ1;
        }
        if (this.f0 == null) {
            this.f0 = AbstractC5030if3.f(E0(), null, 4, new C3471cq2(this, null), 1);
        }
        R0(c7613sJ1, enumC7881tJ1);
        List list = c7613sJ1.a;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (!AbstractC7158qc3.e((C9489zJ1) list.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (!(!z)) {
            c7613sJ1 = null;
        }
        this.j0 = c7613sJ1;
    }

    public final Object Q0(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC4174fU interfaceC4174fU) {
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
        c2181Uz.w();
        C3204bq2 c3204bq2 = new C3204bq2(this, c2181Uz);
        synchronized (this.h0) {
            this.h0.c(c3204bq2);
            new C9277yX1(AbstractC3162bg3.d(AbstractC3162bg3.a(c3204bq2, interfaceC0555Fi0, c3204bq2)), XU.O).l(UG2.a);
        }
        c2181Uz.y(new C2316Wg2(c3204bq2, 5));
        return c2181Uz.u();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x003c A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:6:0x000d, B:13:0x001b, B:15:0x0021, B:16:0x0024, B:18:0x002c, B:20:0x0030, B:21:0x0035, B:26:0x003c, B:28:0x0042, B:29:0x0045, B:31:0x004d, B:33:0x0051), top: B:45:0x000d }] */
    public final void R0(C7613sJ1 c7613sJ1, EnumC7881tJ1 enumC7881tJ1) {
        C8266uk1 c8266uk1;
        int i;
        Object[] objArr;
        int i2;
        C3204bq2 c3204bq2;
        InterfaceC2077Tz interfaceC2077Tz;
        InterfaceC2077Tz interfaceC2077Tz2;
        synchronized (this.h0) {
            C8266uk1 c8266uk2 = this.i0;
            c8266uk2.d(c8266uk2.Q, this.h0);
        }
        try {
            int iOrdinal = enumC7881tJ1.ordinal();
            if (iOrdinal == 0) {
                c8266uk1 = this.i0;
                i = c8266uk1.Q;
                if (i > 0) {
                    objArr = c8266uk1.O;
                    i2 = 0;
                    do {
                        c3204bq2 = (C3204bq2) objArr[i2];
                        if (enumC7881tJ1 == c3204bq2.R && (interfaceC2077Tz = c3204bq2.Q) != null) {
                            c3204bq2.Q = null;
                            interfaceC2077Tz.l(c7613sJ1);
                        }
                        i2++;
                    } while (i2 < i);
                }
            } else if (iOrdinal == 1) {
                C8266uk1 c8266uk3 = this.i0;
                int i3 = c8266uk3.Q;
                if (i3 > 0) {
                    int i4 = i3 - 1;
                    Object[] objArr2 = c8266uk3.O;
                    do {
                        C3204bq2 c3204bq3 = (C3204bq2) objArr2[i4];
                        if (enumC7881tJ1 == c3204bq3.R && (interfaceC2077Tz2 = c3204bq3.Q) != null) {
                            c3204bq3.Q = null;
                            interfaceC2077Tz2.l(c7613sJ1);
                        }
                        i4--;
                    } while (i4 >= 0);
                }
            } else if (iOrdinal == 2) {
                c8266uk1 = this.i0;
                i = c8266uk1.Q;
                if (i > 0) {
                    objArr = c8266uk1.O;
                    i2 = 0;
                    do {
                        c3204bq2 = (C3204bq2) objArr[i2];
                        if (enumC7881tJ1 == c3204bq2.R) {
                            c3204bq2.Q = null;
                            interfaceC2077Tz.l(c7613sJ1);
                        }
                        i2++;
                    } while (i2 < i);
                }
            }
        } finally {
            this.i0.h();
        }
    }

    public final void S0() {
        C2020Tk2 c2020Tk2 = this.f0;
        if (c2020Tk2 != null) {
            c2020Tk2.E(new XL0("Pointer input was reset", 4));
            this.f0 = null;
        }
    }

    @Override // defpackage.GY
    public final float a() {
        return S03.h(this).f0.a();
    }

    @Override // defpackage.CJ1
    public final void k0() {
        S0();
    }

    @Override // defpackage.CJ1
    public final void m() {
        S0();
    }

    @Override // defpackage.CJ1
    public final void m0() {
        C7613sJ1 c7613sJ1 = this.j0;
        if (c7613sJ1 == null) {
            return;
        }
        List list = c7613sJ1.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!(!((C9489zJ1) list.get(i)).d)) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    C9489zJ1 c9489zJ1 = (C9489zJ1) list.get(i2);
                    long j = c9489zJ1.a;
                    boolean z = c9489zJ1.d;
                    long j2 = c9489zJ1.b;
                    long j3 = c9489zJ1.c;
                    arrayList.add(new C9489zJ1(j, j2, j3, false, c9489zJ1.e, j2, j3, z, z, 1, 0L));
                }
                C7613sJ1 c7613sJ2 = new C7613sJ1(arrayList, null);
                this.g0 = c7613sJ2;
                R0(c7613sJ2, EnumC7881tJ1.O);
                R0(c7613sJ2, EnumC7881tJ1.P);
                R0(c7613sJ2, EnumC7881tJ1.Q);
                this.j0 = null;
                return;
            }
        }
    }

    @Override // defpackage.GY
    public final float p() {
        return S03.h(this).f0.p();
    }
}
