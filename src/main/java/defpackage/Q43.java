package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Q43 implements InterfaceC8822wp1 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final C8494vc0 g = new C8494vc0("key", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(1))));
    public static final C8494vc0 h = new C8494vc0("value", AbstractC3708dj.o(AbstractC8442vP2.g(M43.class, new C9425z43(2))));
    public static final TZ2 i = new TZ2(2);
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final InterfaceC8554vp1 d;
    public final EM1 e = new EM1(this, 2);

    public Q43(ByteArrayOutputStream byteArrayOutputStream, Map map, Map map2, InterfaceC8554vp1 interfaceC8554vp1) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = interfaceC8554vp1;
    }

    public static int f(C8494vc0 c8494vc0) {
        M43 m43 = (M43) c8494vc0.b(M43.class);
        if (m43 != null) {
            return ((C9425z43) m43).a;
        }
        throw new C60("Field has no @Protobuf config");
    }

    @Override // defpackage.InterfaceC8822wp1
    public final InterfaceC8822wp1 a(C8494vc0 c8494vc0, Object obj) {
        b(c8494vc0, obj, true);
        return this;
    }

    public final void b(C8494vc0 c8494vc0, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            h((f(c8494vc0) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            h(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                b(c8494vc0, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                g(i, c8494vc0, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            h((f(c8494vc0) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            h((f(c8494vc0) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z && jLongValue == 0) {
                return;
            }
            M43 m43 = (M43) c8494vc0.b(M43.class);
            if (m43 == null) {
                throw new C60("Field has no @Protobuf config");
            }
            h(((C9425z43) m43).a << 3);
            i(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            c(c8494vc0, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            h((f(c8494vc0) << 3) | 2);
            h(bArr.length);
            this.a.write(bArr);
            return;
        }
        InterfaceC8554vp1 interfaceC8554vp1 = (InterfaceC8554vp1) this.b.get(obj.getClass());
        if (interfaceC8554vp1 != null) {
            g(interfaceC8554vp1, c8494vc0, obj, z);
            return;
        }
        PJ2 pj2 = (PJ2) this.c.get(obj.getClass());
        if (pj2 != null) {
            EM1 em1 = this.e;
            em1.b = false;
            em1.d = c8494vc0;
            em1.c = z;
            pj2.a(obj, em1);
            return;
        }
        if (obj instanceof I43) {
            c(c8494vc0, ((I43) obj).a(), true);
        } else if (obj instanceof Enum) {
            c(c8494vc0, ((Enum) obj).ordinal(), true);
        } else {
            g(this.d, c8494vc0, obj, z);
        }
    }

    public final void c(C8494vc0 c8494vc0, int i2, boolean z) {
        if (z && i2 == 0) {
            return;
        }
        M43 m43 = (M43) c8494vc0.b(M43.class);
        if (m43 == null) {
            throw new C60("Field has no @Protobuf config");
        }
        h(((C9425z43) m43).a << 3);
        h(i2);
    }

    @Override // defpackage.InterfaceC8822wp1
    public final /* synthetic */ InterfaceC8822wp1 d(C8494vc0 c8494vc0, int i2) {
        c(c8494vc0, i2, true);
        return this;
    }

    @Override // defpackage.InterfaceC8822wp1
    public final InterfaceC8822wp1 e(C8494vc0 c8494vc0, long j) throws IOException {
        if (j != 0) {
            M43 m43 = (M43) c8494vc0.b(M43.class);
            if (m43 == null) {
                throw new C60("Field has no @Protobuf config");
            }
            h(((C9425z43) m43).a << 3);
            i(j);
        }
        return this;
    }

    public final void g(InterfaceC8554vp1 interfaceC8554vp1, C8494vc0 c8494vc0, Object obj, boolean z) throws IOException {
        C4679hM0 c4679hM0 = new C4679hM0(2);
        c4679hM0.P = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = c4679hM0;
            try {
                interfaceC8554vp1.a(obj, this);
                this.a = outputStream;
                long j = c4679hM0.P;
                c4679hM0.close();
                if (z && j == 0) {
                    return;
                }
                h((f(c8494vc0) << 3) | 2);
                i(j);
                interfaceC8554vp1.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c4679hM0.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void h(int i2) throws IOException {
        while (true) {
            int i3 = i2 & 127;
            if ((i2 & (-128)) == 0) {
                this.a.write(i3);
                return;
            } else {
                this.a.write(i3 | 128);
                i2 >>>= 7;
            }
        }
    }

    public final void i(long j) throws IOException {
        while (true) {
            int i2 = ((int) j) & 127;
            if (((-128) & j) == 0) {
                this.a.write(i2);
                return;
            } else {
                this.a.write(i2 | 128);
                j >>>= 7;
            }
        }
    }
}
