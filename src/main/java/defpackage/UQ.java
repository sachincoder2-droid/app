package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class UQ extends C2053Tt {
    public final int a0;

    public UQ(int i, int i2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(i, interfaceC0139Bi0);
        this.a0 = i2;
        if (i2 != 1) {
            if (i < 1) {
                throw new IllegalArgumentException(AbstractC1329Mu.g("Buffered channel capacity must be at least 1, but ", i, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + DQ1.a(C2053Tt.class).b() + " instead").toString());
        }
    }

    @Override // defpackage.C2053Tt
    public final boolean A() {
        return this.a0 == 2;
    }

    public final Object M(Object obj, boolean z) {
        MD md;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        C6288nN c6288nNJ;
        UG2 ug2 = UG2.a;
        if (this.a0 == 3) {
            Object objS = super.s(obj);
            if ((!(objS instanceof KD)) || (objS instanceof JD)) {
                return objS;
            }
            if (!z || (interfaceC0139Bi0 = this.P) == null || (c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, obj, null)) == null) {
                return ug2;
            }
            throw c6288nNJ;
        }
        ES1 es1 = AbstractC2261Vt.d;
        MD md2 = (MD) C2053Tt.V.get(this);
        while (true) {
            long andIncrement = C2053Tt.R.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zY = y(andIncrement, false);
            int i = AbstractC2261Vt.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (md2.Q != j3) {
                MD mdC = C2053Tt.c(this, j3, md2);
                if (mdC != null) {
                    md = mdC;
                } else if (zY) {
                    return new JD(v());
                }
            } else {
                md = md2;
            }
            int iE = C2053Tt.e(this, md, i2, obj, j, es1, zY);
            if (iE == 0) {
                md.a();
                return ug2;
            }
            if (iE == 1) {
                return ug2;
            }
            if (iE == 2) {
                if (zY) {
                    md.i();
                    return new JD(v());
                }
                XP2 xp2 = es1 instanceof XP2 ? (XP2) es1 : null;
                if (xp2 != null) {
                    xp2.a(md, i2 + i);
                }
                j((md.Q * j2) + ((long) i2));
                return ug2;
            }
            if (iE == 3) {
                throw new IllegalStateException("unexpected".toString());
            }
            if (iE == 4) {
                if (j < C2053Tt.S.get(this)) {
                    md.a();
                }
                return new JD(v());
            }
            if (iE == 5) {
                md.a();
            }
            md2 = md;
        }
    }

    @Override // defpackage.C2053Tt, defpackage.C42
    public final Object k(InterfaceC4174fU interfaceC4174fU, Object obj) throws Throwable {
        C6288nN c6288nNJ;
        if (!(M(obj, true) instanceof JD)) {
            return UG2.a;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.P;
        if (interfaceC0139Bi0 == null || (c6288nNJ = AbstractC4088f83.j(interfaceC0139Bi0, obj, null)) == null) {
            throw v();
        }
        AbstractC4887i73.a(c6288nNJ, v());
        throw c6288nNJ;
    }

    @Override // defpackage.C2053Tt, defpackage.C42
    public final Object s(Object obj) {
        return M(obj, false);
    }
}
