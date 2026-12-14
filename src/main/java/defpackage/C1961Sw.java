package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: renamed from: Sw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1961Sw {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public Object e;

    public C1961Sw(int i, byte b) {
        this.a = i;
        switch (i) {
            case 3:
                break;
            default:
                this.e = new LinkedHashMap();
                break;
        }
    }

    public void A(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 0) {
            do {
                list.add(Long.valueOf(abstractC5212jM.v()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iD = abstractC5212jM.d() + abstractC5212jM.z();
        do {
            list.add(Long.valueOf(abstractC5212jM.v()));
        } while (abstractC5212jM.d() < iD);
        E(iD);
    }

    public void B(List list, boolean z) throws C8928xD0 {
        String strW;
        int iY;
        int iY2;
        if ((this.b & 7) != 2) {
            throw C9196yD0.b();
        }
        boolean z2 = list instanceof HK0;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (z2 && !z) {
            HK0 hk0 = (HK0) list;
            do {
                hk0.c(n());
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY2 = abstractC5212jM.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        do {
            if (z) {
                F(2);
                strW = abstractC5212jM.x();
            } else {
                F(2);
                strW = abstractC5212jM.w();
            }
            list.add(strW);
            if (abstractC5212jM.f()) {
                return;
            } else {
                iY = abstractC5212jM.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void C(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 0) {
            do {
                list.add(Integer.valueOf(abstractC5212jM.z()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iD = abstractC5212jM.d() + abstractC5212jM.z();
        do {
            list.add(Integer.valueOf(abstractC5212jM.z()));
        } while (abstractC5212jM.d() < iD);
        E(iD);
    }

    public void D(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 0) {
            do {
                list.add(Long.valueOf(abstractC5212jM.A()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iD = abstractC5212jM.d() + abstractC5212jM.z();
        do {
            list.add(Long.valueOf(abstractC5212jM.A()));
        } while (abstractC5212jM.d() < iD);
        E(iD);
    }

    public void E(int i) throws C9196yD0 {
        if (((AbstractC5212jM) this.e).d() != i) {
            throw C9196yD0.e();
        }
    }

    public void F(int i) throws C8928xD0 {
        if ((this.b & 7) != i) {
            throw C9196yD0.b();
        }
    }

    public boolean G() {
        int i;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (abstractC5212jM.f() || (i = this.b) == this.c) {
            return false;
        }
        return abstractC5212jM.B(i);
    }

    public synchronized void H() {
        this.b++;
    }

    public synchronized void a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LinkedHashMap) this.e).remove((String) it.next());
        }
    }

    public int b() {
        return this.d - this.c;
    }

    public synchronized void c() {
        this.c++;
    }

    public int d() {
        int i = this.d;
        if (i != 0) {
            this.b = i;
            this.d = 0;
        } else {
            this.b = ((AbstractC5212jM) this.e).y();
        }
        int i2 = this.b;
        return (i2 == 0 || i2 == this.c) ? Reader.READ_DONE : i2 >>> 3;
    }

    public int e(int i) {
        return ((C2475Xu1) this.e).c[this.c + i];
    }

    public Object f(int i) {
        return ((C2475Xu1) this.e).e[this.d + i];
    }

    public synchronized void g(long j, String str, String str2) {
        if (str.length() == 0) {
            return;
        }
        ((LinkedHashMap) this.e).put(str, new C1753Qw(this.b, this.c, this.d, j, str2));
        if (((LinkedHashMap) this.e).size() > 64) {
            Iterator it = ((LinkedHashMap) this.e).entrySet().iterator();
            if (it.hasNext()) {
                it.next();
                it.remove();
            }
        }
    }

    public void h(Object obj, GZ1 gz1, R80 r80) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            gz1.a(obj, this, r80);
            if (this.b != this.c) {
                throw new C9196yD0("Failed to parse the message.");
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public void i(Object obj, GZ1 gz1, R80 r80) throws C9196yD0 {
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        int iZ = abstractC5212jM.z();
        if (abstractC5212jM.O >= abstractC5212jM.P) {
            throw new C9196yD0("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int i = abstractC5212jM.i(iZ);
        abstractC5212jM.O++;
        gz1.a(obj, this, r80);
        abstractC5212jM.c(0);
        abstractC5212jM.O--;
        abstractC5212jM.h(i);
    }

    public float j() {
        int i = this.d;
        if (i == 0) {
            return 0.0f;
        }
        int i2 = this.c;
        float f = ((float[]) this.e)[i2];
        this.c = (i2 + 1) & this.b;
        this.d = i - 1;
        return f;
    }

    public void k(float f) {
        int i = this.d;
        float[] fArr = (float[]) this.e;
        int length = fArr.length;
        int i2 = this.b;
        if (i == length) {
            this.c = (this.c + 1) & i2;
            this.d = i - 1;
        }
        int i3 = this.c;
        int i4 = this.d;
        fArr[(i3 + i4) & i2] = f;
        this.d = i4 + 1;
    }

    public void l(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            k(0.0f);
        }
    }

    public void m(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 0) {
            do {
                list.add(Boolean.valueOf(abstractC5212jM.j()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iD = abstractC5212jM.d() + abstractC5212jM.z();
        do {
            list.add(Boolean.valueOf(abstractC5212jM.j()));
        } while (abstractC5212jM.d() < iD);
        E(iD);
    }

    public C1745Qu n() throws C8928xD0 {
        F(2);
        return ((AbstractC5212jM) this.e).k();
    }

    public void o(List list) throws C8928xD0 {
        int iY;
        if ((this.b & 7) != 2) {
            throw C9196yD0.b();
        }
        do {
            list.add(n());
            AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
            if (abstractC5212jM.f()) {
                return;
            } else {
                iY = abstractC5212jM.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void p(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 1) {
            do {
                list.add(Double.valueOf(abstractC5212jM.l()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iZ = abstractC5212jM.z();
        if ((iZ & 7) != 0) {
            throw new C9196yD0("Failed to parse the message.");
        }
        int iD = abstractC5212jM.d() + iZ;
        do {
            list.add(Double.valueOf(abstractC5212jM.l()));
        } while (abstractC5212jM.d() < iD);
    }

    public void q(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 0) {
            do {
                list.add(Integer.valueOf(abstractC5212jM.m()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iD = abstractC5212jM.d() + abstractC5212jM.z();
        do {
            list.add(Integer.valueOf(abstractC5212jM.m()));
        } while (abstractC5212jM.d() < iD);
        E(iD);
    }

    public Object r(KV2 kv2, Class cls, R80 r80) throws C9196yD0 {
        int iOrdinal = kv2.ordinal();
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        switch (iOrdinal) {
            case 0:
                F(1);
                return Double.valueOf(abstractC5212jM.l());
            case 1:
                F(5);
                return Float.valueOf(abstractC5212jM.p());
            case 2:
                F(0);
                return Long.valueOf(abstractC5212jM.r());
            case 3:
                F(0);
                return Long.valueOf(abstractC5212jM.A());
            case 4:
                F(0);
                return Integer.valueOf(abstractC5212jM.q());
            case 5:
                F(1);
                return Long.valueOf(abstractC5212jM.o());
            case 6:
                F(5);
                return Integer.valueOf(abstractC5212jM.n());
            case 7:
                F(0);
                return Boolean.valueOf(abstractC5212jM.j());
            case 8:
                F(2);
                return abstractC5212jM.x();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                F(2);
                GZ1 gz1A = AM1.c.a(cls);
                AbstractC0979Jk0 abstractC0979Jk0NewInstance = gz1A.newInstance();
                i(abstractC0979Jk0NewInstance, gz1A, r80);
                gz1A.makeImmutable(abstractC0979Jk0NewInstance);
                return abstractC0979Jk0NewInstance;
            case 11:
                return n();
            case 12:
                F(0);
                return Integer.valueOf(abstractC5212jM.z());
            case TYPE_UINT32_VALUE:
                F(0);
                return Integer.valueOf(abstractC5212jM.m());
            case TYPE_ENUM_VALUE:
                F(5);
                return Integer.valueOf(abstractC5212jM.s());
            case TYPE_SFIXED32_VALUE:
                F(1);
                return Long.valueOf(abstractC5212jM.t());
            case 16:
                F(0);
                return Integer.valueOf(abstractC5212jM.u());
            case TYPE_SINT32_VALUE:
                F(0);
                return Long.valueOf(abstractC5212jM.v());
        }
    }

    public void s(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 2) {
            int iZ = abstractC5212jM.z();
            if ((iZ & 3) != 0) {
                throw new C9196yD0("Failed to parse the message.");
            }
            int iD = abstractC5212jM.d() + iZ;
            do {
                list.add(Integer.valueOf(abstractC5212jM.n()));
            } while (abstractC5212jM.d() < iD);
            return;
        }
        if (i != 5) {
            throw C9196yD0.b();
        }
        do {
            list.add(Integer.valueOf(abstractC5212jM.n()));
            if (abstractC5212jM.f()) {
                return;
            } else {
                iY = abstractC5212jM.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void t(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 1) {
            do {
                list.add(Long.valueOf(abstractC5212jM.o()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iZ = abstractC5212jM.z();
        if ((iZ & 7) != 0) {
            throw new C9196yD0("Failed to parse the message.");
        }
        int iD = abstractC5212jM.d() + iZ;
        do {
            list.add(Long.valueOf(abstractC5212jM.o()));
        } while (abstractC5212jM.d() < iD);
    }

    public String toString() {
        switch (this.a) {
            case 3:
                return "";
            default:
                return super.toString();
        }
    }

    public void u(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 2) {
            int iZ = abstractC5212jM.z();
            if ((iZ & 3) != 0) {
                throw new C9196yD0("Failed to parse the message.");
            }
            int iD = abstractC5212jM.d() + iZ;
            do {
                list.add(Float.valueOf(abstractC5212jM.p()));
            } while (abstractC5212jM.d() < iD);
            return;
        }
        if (i != 5) {
            throw C9196yD0.b();
        }
        do {
            list.add(Float.valueOf(abstractC5212jM.p()));
            if (abstractC5212jM.f()) {
                return;
            } else {
                iY = abstractC5212jM.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void v(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 0) {
            do {
                list.add(Integer.valueOf(abstractC5212jM.q()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iD = abstractC5212jM.d() + abstractC5212jM.z();
        do {
            list.add(Integer.valueOf(abstractC5212jM.q()));
        } while (abstractC5212jM.d() < iD);
        E(iD);
    }

    public void w(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 0) {
            do {
                list.add(Long.valueOf(abstractC5212jM.r()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iD = abstractC5212jM.d() + abstractC5212jM.z();
        do {
            list.add(Long.valueOf(abstractC5212jM.r()));
        } while (abstractC5212jM.d() < iD);
        E(iD);
    }

    public void x(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 2) {
            int iZ = abstractC5212jM.z();
            if ((iZ & 3) != 0) {
                throw new C9196yD0("Failed to parse the message.");
            }
            int iD = abstractC5212jM.d() + iZ;
            do {
                list.add(Integer.valueOf(abstractC5212jM.s()));
            } while (abstractC5212jM.d() < iD);
            return;
        }
        if (i != 5) {
            throw C9196yD0.b();
        }
        do {
            list.add(Integer.valueOf(abstractC5212jM.s()));
            if (abstractC5212jM.f()) {
                return;
            } else {
                iY = abstractC5212jM.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void y(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 1) {
            do {
                list.add(Long.valueOf(abstractC5212jM.t()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iZ = abstractC5212jM.z();
        if ((iZ & 7) != 0) {
            throw new C9196yD0("Failed to parse the message.");
        }
        int iD = abstractC5212jM.d() + iZ;
        do {
            list.add(Long.valueOf(abstractC5212jM.t()));
        } while (abstractC5212jM.d() < iD);
    }

    public void z(List list) throws C9196yD0 {
        int iY;
        int i = this.b & 7;
        AbstractC5212jM abstractC5212jM = (AbstractC5212jM) this.e;
        if (i == 0) {
            do {
                list.add(Integer.valueOf(abstractC5212jM.u()));
                if (abstractC5212jM.f()) {
                    return;
                } else {
                    iY = abstractC5212jM.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw C9196yD0.b();
        }
        int iD = abstractC5212jM.d() + abstractC5212jM.z();
        do {
            list.add(Integer.valueOf(abstractC5212jM.u()));
        } while (abstractC5212jM.d() < iD);
        E(iD);
    }

    public C1961Sw(AbstractC5212jM abstractC5212jM) {
        this.a = 1;
        this.d = 0;
        Charset charset = AbstractC7049qC0.a;
        this.e = abstractC5212jM;
        abstractC5212jM.R = this;
    }

    public C1961Sw(int i) {
        this.a = 2;
        int iHighestOneBit = Integer.highestOneBit(Math.max(2, i) - 1) << 1;
        this.e = new float[iHighestOneBit];
        this.b = iHighestOneBit - 1;
    }

    public C1961Sw(C2475Xu1 c2475Xu1) {
        this.a = 4;
        this.e = c2475Xu1;
    }
}
