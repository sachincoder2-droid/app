package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class Z70 {
    public final /* synthetic */ int a = 0;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public Z70(C4420gO1 c4420gO1, C3015b80 c3015b80, InterfaceC2747a80 interfaceC2747a80) {
        C8289uq0 c8289uq0 = C8289uq0.f0;
        this.d = c4420gO1;
        this.e = c8289uq0;
        this.f = c3015b80;
        this.g = interfaceC2747a80;
        this.h = interfaceC2747a80.h();
    }

    public IOException a(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            d(iOException);
        }
        C8289uq0 c8289uq0 = (C8289uq0) this.e;
        if (z2) {
            if (iOException != null) {
                c8289uq0.getClass();
            } else {
                c8289uq0.getClass();
            }
        }
        if (z) {
            if (iOException != null) {
                c8289uq0.getClass();
            } else {
                c8289uq0.getClass();
            }
        }
        return ((C4420gO1) this.d).i(this, z2, z, iOException);
    }

    public C6026mO1 b(GU1 gu1) throws IOException {
        InterfaceC2747a80 interfaceC2747a80 = (InterfaceC2747a80) this.g;
        try {
            String strD = gu1.T.d("Content-Type");
            if (strD == null) {
                strD = null;
            }
            long jF = interfaceC2747a80.f(gu1);
            return new C6026mO1(strD, jF, new C3349cO1(new Y70(this, interfaceC2747a80.b(gu1), jF)), 0);
        } catch (IOException e) {
            ((C8289uq0) this.e).getClass();
            d(e);
            throw e;
        }
    }

    public FU1 c(boolean z) throws IOException {
        try {
            FU1 fu1G = ((InterfaceC2747a80) this.g).g(z);
            if (fu1G != null) {
                fu1G.m = this;
            }
            return fu1G;
        } catch (IOException e) {
            ((C8289uq0) this.e).getClass();
            d(e);
            throw e;
        }
    }

    public void d(IOException iOException) {
        this.c = true;
        ((C3015b80) this.f).b(iOException);
        C5490kO1 c5490kO1H = ((InterfaceC2747a80) this.g).h();
        C4420gO1 c4420gO1 = (C4420gO1) this.d;
        synchronized (c5490kO1H) {
            try {
                if (!(iOException instanceof C4262fn2)) {
                    if (!(c5490kO1H.g != null) || (iOException instanceof WQ)) {
                        c5490kO1H.j = true;
                        if (c5490kO1H.m == 0) {
                            C5490kO1.d(c4420gO1.O, c5490kO1H.b, iOException);
                            c5490kO1H.l++;
                        }
                    }
                } else if (((C4262fn2) iOException).O == 8) {
                    int i = c5490kO1H.n + 1;
                    c5490kO1H.n = i;
                    if (i > 1) {
                        c5490kO1H.j = true;
                        c5490kO1H.l++;
                    }
                } else if (((C4262fn2) iOException).O != 9 || !c4420gO1.d0) {
                    c5490kO1H.j = true;
                    c5490kO1H.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                if (this.b) {
                    arrayList.add("isRegularFile");
                }
                if (this.c) {
                    arrayList.add("isDirectory");
                }
                Long l = (Long) this.d;
                if (l != null) {
                    arrayList.add("byteCount=" + l);
                }
                Long l2 = (Long) this.e;
                if (l2 != null) {
                    arrayList.add("createdAt=" + l2);
                }
                Long l3 = (Long) this.f;
                if (l3 != null) {
                    arrayList.add("lastModifiedAt=" + l3);
                }
                Long l4 = (Long) this.g;
                if (l4 != null) {
                    arrayList.add("lastAccessedAt=" + l4);
                }
                Map map = (Map) this.h;
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return AbstractC6552oM.Q(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public Z70(boolean z, boolean z2, Long l, Long l2, Long l3, Long l4) {
        R50 r50 = R50.O;
        this.b = z;
        this.c = z2;
        this.d = l;
        this.e = l2;
        this.f = l3;
        this.g = l4;
        this.h = PU0.l(r50);
    }
}
