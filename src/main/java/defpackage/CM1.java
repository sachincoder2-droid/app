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

/* JADX INFO: loaded from: classes2.dex */
public final class CM1 implements InterfaceC8822wp1 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final C8494vc0 g = new C8494vc0("key", AbstractC3708dj.o(AbstractC3708dj.n(InterfaceC9501zM1.class, new C2905aj(1))));
    public static final C8494vc0 h = new C8494vc0("value", AbstractC3708dj.o(AbstractC3708dj.n(InterfaceC9501zM1.class, new C2905aj(2))));
    public static final C8932xE0 i = new C8932xE0(1);
    public OutputStream a;
    public final Map b;
    public final Map c;
    public final InterfaceC8554vp1 d;
    public final EM1 e = new EM1(this, 0);

    public CM1(ByteArrayOutputStream byteArrayOutputStream, Map map, Map map2, InterfaceC8554vp1 interfaceC8554vp1) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = interfaceC8554vp1;
    }

    public static int g(C8494vc0 c8494vc0) {
        InterfaceC9501zM1 interfaceC9501zM1 = (InterfaceC9501zM1) c8494vc0.b(InterfaceC9501zM1.class);
        if (interfaceC9501zM1 != null) {
            return ((C2905aj) interfaceC9501zM1).a;
        }
        throw new C60("Field has no @Protobuf config");
    }

    @Override // defpackage.InterfaceC8822wp1
    public final InterfaceC8822wp1 a(C8494vc0 c8494vc0, Object obj) {
        c(c8494vc0, obj, true);
        return this;
    }

    public final void b(C8494vc0 c8494vc0, int i2, boolean z) {
        if (z && i2 == 0) {
            return;
        }
        InterfaceC9501zM1 interfaceC9501zM1 = (InterfaceC9501zM1) c8494vc0.b(InterfaceC9501zM1.class);
        if (interfaceC9501zM1 == null) {
            throw new C60("Field has no @Protobuf config");
        }
        h(((C2905aj) interfaceC9501zM1).a << 3);
        h(i2);
    }

    public final void c(C8494vc0 c8494vc0, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            h((g(c8494vc0) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            h(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                c(c8494vc0, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                f(i, c8494vc0, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            h((g(c8494vc0) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            h((g(c8494vc0) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if (z && jLongValue == 0) {
                return;
            }
            InterfaceC9501zM1 interfaceC9501zM1 = (InterfaceC9501zM1) c8494vc0.b(InterfaceC9501zM1.class);
            if (interfaceC9501zM1 == null) {
                throw new C60("Field has no @Protobuf config");
            }
            h(((C2905aj) interfaceC9501zM1).a << 3);
            i(jLongValue);
            return;
        }
        if (obj instanceof Boolean) {
            b(c8494vc0, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            h((g(c8494vc0) << 3) | 2);
            h(bArr.length);
            this.a.write(bArr);
            return;
        }
        InterfaceC8554vp1 interfaceC8554vp1 = (InterfaceC8554vp1) this.b.get(obj.getClass());
        if (interfaceC8554vp1 != null) {
            f(interfaceC8554vp1, c8494vc0, obj, z);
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
        if (obj instanceof InterfaceC8965xM1) {
            b(c8494vc0, ((InterfaceC8965xM1) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            b(c8494vc0, ((Enum) obj).ordinal(), true);
        } else {
            f(this.d, c8494vc0, obj, z);
        }
    }

    @Override // defpackage.InterfaceC8822wp1
    public final InterfaceC8822wp1 d(C8494vc0 c8494vc0, int i2) {
        b(c8494vc0, i2, true);
        return this;
    }

    @Override // defpackage.InterfaceC8822wp1
    public final InterfaceC8822wp1 e(C8494vc0 c8494vc0, long j) throws IOException {
        if (j != 0) {
            InterfaceC9501zM1 interfaceC9501zM1 = (InterfaceC9501zM1) c8494vc0.b(InterfaceC9501zM1.class);
            if (interfaceC9501zM1 == null) {
                throw new C60("Field has no @Protobuf config");
            }
            h(((C2905aj) interfaceC9501zM1).a << 3);
            i(j);
        }
        return this;
    }

    public final void f(InterfaceC8554vp1 interfaceC8554vp1, C8494vc0 c8494vc0, Object obj, boolean z) throws IOException {
        C4679hM0 c4679hM0 = new C4679hM0(0);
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
                h((g(c8494vc0) << 3) | 2);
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
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    public final void i(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }
}
