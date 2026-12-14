package defpackage;

import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes2.dex */
public final class XF2 extends WF2 {
    public final /* synthetic */ int a;

    public /* synthetic */ XF2(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e0  */
    @Override // defpackage.WF2
    public final Object read(HE0 he0) {
        boolean zQ;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                he0.c();
                while (he0.H()) {
                    try {
                        arrayList.add(Integer.valueOf(he0.U()));
                    } catch (NumberFormatException e) {
                        throw new CE0(e);
                    }
                }
                he0.w();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            case 1:
                if (he0.s0() == IE0.W) {
                    he0.c0();
                    return null;
                }
                String strG0 = he0.g0();
                if (strG0.length() == 1) {
                    return Character.valueOf(strG0.charAt(0));
                }
                throw new CE0("Expecting character, got: ".concat(strG0));
            case 2:
                IE0 ie0S0 = he0.s0();
                if (ie0S0 != IE0.W) {
                    return ie0S0 == IE0.V ? Boolean.toString(he0.Q()) : he0.g0();
                }
                he0.c0();
                return null;
            case 3:
                if (he0.s0() != IE0.W) {
                    return new StringBuilder(he0.g0());
                }
                he0.c0();
                return null;
            case 4:
                if (he0.s0() != IE0.W) {
                    return new StringBuffer(he0.g0());
                }
                he0.c0();
                return null;
            case 5:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 6:
                if (he0.s0() == IE0.W) {
                    he0.c0();
                    return null;
                }
                String strG1 = he0.g0();
                if ("null".equals(strG1)) {
                    return null;
                }
                return new URL(strG1);
            case 7:
                if (he0.s0() == IE0.W) {
                    he0.c0();
                    return null;
                }
                try {
                    String strG2 = he0.g0();
                    if ("null".equals(strG2)) {
                        return null;
                    }
                    return new URI(strG2);
                } catch (URISyntaxException e2) {
                    throw new CE0(e2);
                }
            case 8:
                if (he0.s0() != IE0.W) {
                    return InetAddress.getByName(he0.g0());
                }
                he0.c0();
                return null;
            case 9:
                if (he0.s0() != IE0.W) {
                    return UUID.fromString(he0.g0());
                }
                he0.c0();
                return null;
            case 10:
                return Currency.getInstance(he0.g0());
            case 11:
                if (he0.s0() == IE0.W) {
                    he0.c0();
                    return null;
                }
                he0.d();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (he0.s0() != IE0.R) {
                    String strV = he0.V();
                    int iU = he0.U();
                    if ("year".equals(strV)) {
                        i2 = iU;
                    } else if ("month".equals(strV)) {
                        i3 = iU;
                    } else if ("dayOfMonth".equals(strV)) {
                        i4 = iU;
                    } else if ("hourOfDay".equals(strV)) {
                        i5 = iU;
                    } else if ("minute".equals(strV)) {
                        i6 = iU;
                    } else if ("second".equals(strV)) {
                        i7 = iU;
                    }
                }
                he0.y();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            case 12:
                if (he0.s0() == IE0.W) {
                    he0.c0();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(he0.g0(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            case TYPE_UINT32_VALUE:
                return read(he0);
            case TYPE_ENUM_VALUE:
                BitSet bitSet = new BitSet();
                he0.c();
                IE0 ie0S1 = he0.s0();
                int i8 = 0;
                while (ie0S1 != IE0.P) {
                    int iOrdinal = ie0S1.ordinal();
                    boolean z = true;
                    if (iOrdinal == 5) {
                        String strG3 = he0.g0();
                        try {
                            if (Integer.parseInt(strG3) == 0) {
                                z = false;
                            }
                            zQ = z;
                        } catch (NumberFormatException unused) {
                            throw new CE0(AbstractC1329Mu.h("Error: Expecting: bitset number value (1, 0), Found: ", strG3));
                        }
                    } else if (iOrdinal == 6) {
                        if (he0.U() == 0) {
                            z = false;
                        }
                        zQ = z;
                    } else {
                        if (iOrdinal != 7) {
                            throw new CE0("Invalid bitset value type: " + ie0S1);
                        }
                        zQ = he0.Q();
                    }
                    if (zQ) {
                        bitSet.set(i8);
                    }
                    i8++;
                    ie0S1 = he0.s0();
                }
                he0.w();
                return bitSet;
            case TYPE_SFIXED32_VALUE:
                IE0 ie0S2 = he0.s0();
                if (ie0S2 != IE0.W) {
                    return ie0S2 == IE0.T ? Boolean.valueOf(Boolean.parseBoolean(he0.g0())) : Boolean.valueOf(he0.Q());
                }
                he0.c0();
                return null;
            case 16:
                if (he0.s0() == IE0.W) {
                    he0.c0();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) he0.U());
                } catch (NumberFormatException e3) {
                    throw new CE0(e3);
                }
            case TYPE_SINT32_VALUE:
                if (he0.s0() == IE0.W) {
                    he0.c0();
                    return null;
                }
                try {
                    return Short.valueOf((short) he0.U());
                } catch (NumberFormatException e4) {
                    throw new CE0(e4);
                }
            case TYPE_SINT64_VALUE:
                if (he0.s0() == IE0.W) {
                    he0.c0();
                    return null;
                }
                try {
                    return Integer.valueOf(he0.U());
                } catch (NumberFormatException e5) {
                    throw new CE0(e5);
                }
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                try {
                    return new AtomicInteger(he0.U());
                } catch (NumberFormatException e6) {
                    throw new CE0(e6);
                }
            default:
                return new AtomicBoolean(he0.Q());
        }
    }

    public void write(OE0 oe0, BE0 be0) throws IOException {
        if (be0 == null || (be0 instanceof DE0)) {
            oe0.F();
            return;
        }
        if (be0 instanceof GE0) {
            GE0 ge0I = be0.i();
            Serializable serializable = ge0I.O;
            if (serializable instanceof Number) {
                oe0.U(ge0I.k());
                return;
            } else if (serializable instanceof Boolean) {
                oe0.W(ge0I.e());
                return;
            } else {
                oe0.V(ge0I.l());
                return;
            }
        }
        if (be0 instanceof C8664wE0) {
            oe0.d();
            Iterator it = be0.g().O.iterator();
            while (it.hasNext()) {
                write(oe0, (BE0) it.next());
            }
            oe0.w();
            return;
        }
        if (!(be0 instanceof EE0)) {
            throw new IllegalArgumentException("Couldn't write " + be0.getClass());
        }
        oe0.g();
        Iterator it2 = ((WN0) be0.h().O.entrySet()).iterator();
        while (((VN0) it2).hasNext()) {
            XN0 xn0B = ((VN0) it2).b();
            oe0.C((String) xn0B.getKey());
            write(oe0, (BE0) xn0B.getValue());
        }
        oe0.y();
    }

    @Override // defpackage.WF2
    public final void write(OE0 oe0, Object obj) throws IOException {
        switch (this.a) {
            case 0:
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                oe0.d();
                int length = atomicIntegerArray.length();
                for (int i = 0; i < length; i++) {
                    oe0.O(atomicIntegerArray.get(i));
                }
                oe0.w();
                return;
            case 1:
                Character ch = (Character) obj;
                oe0.V(ch == null ? null : String.valueOf(ch));
                return;
            case 2:
                oe0.V((String) obj);
                return;
            case 3:
                StringBuilder sb = (StringBuilder) obj;
                oe0.V(sb == null ? null : sb.toString());
                return;
            case 4:
                StringBuffer stringBuffer = (StringBuffer) obj;
                oe0.V(stringBuffer == null ? null : stringBuffer.toString());
                return;
            case 5:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 6:
                URL url = (URL) obj;
                oe0.V(url == null ? null : url.toExternalForm());
                return;
            case 7:
                URI uri = (URI) obj;
                oe0.V(uri == null ? null : uri.toASCIIString());
                return;
            case 8:
                InetAddress inetAddress = (InetAddress) obj;
                oe0.V(inetAddress == null ? null : inetAddress.getHostAddress());
                return;
            case 9:
                UUID uuid = (UUID) obj;
                oe0.V(uuid == null ? null : uuid.toString());
                return;
            case 10:
                oe0.V(((Currency) obj).getCurrencyCode());
                return;
            case 11:
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    oe0.F();
                    return;
                }
                oe0.g();
                oe0.C("year");
                oe0.O(calendar.get(1));
                oe0.C("month");
                oe0.O(calendar.get(2));
                oe0.C("dayOfMonth");
                oe0.O(calendar.get(5));
                oe0.C("hourOfDay");
                oe0.O(calendar.get(11));
                oe0.C("minute");
                oe0.O(calendar.get(12));
                oe0.C("second");
                oe0.O(calendar.get(13));
                oe0.y();
                return;
            case 12:
                Locale locale = (Locale) obj;
                oe0.V(locale == null ? null : locale.toString());
                return;
            case TYPE_UINT32_VALUE:
                write(oe0, (BE0) obj);
                return;
            case TYPE_ENUM_VALUE:
                BitSet bitSet = (BitSet) obj;
                oe0.d();
                int length2 = bitSet.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    oe0.O(bitSet.get(i2) ? 1L : 0L);
                }
                oe0.w();
                return;
            case TYPE_SFIXED32_VALUE:
                oe0.Q((Boolean) obj);
                return;
            case 16:
                oe0.U((Number) obj);
                return;
            case TYPE_SINT32_VALUE:
                oe0.U((Number) obj);
                return;
            case TYPE_SINT64_VALUE:
                oe0.U((Number) obj);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                oe0.O(((AtomicInteger) obj).get());
                return;
            default:
                oe0.W(((AtomicBoolean) obj).get());
                return;
        }
    }

    @Override // defpackage.WF2
    public BE0 read(HE0 he0) {
        if (he0 instanceof KE0) {
            KE0 ke0 = (KE0) he0;
            IE0 ie0S0 = ke0.s0();
            IE0 ie0 = IE0.S;
            if (ie0S0 != ie0 && ie0S0 != IE0.P && ie0S0 != IE0.R && ie0S0 != IE0.X) {
                BE0 be0 = (BE0) ke0.y0();
                if (ke0.s0() == ie0) {
                    ke0.V();
                    ke0.f0[ke0.e0 - 2] = "null";
                } else {
                    ke0.z0();
                    int i = ke0.e0;
                    if (i > 0) {
                        ke0.f0[i - 1] = "null";
                    }
                }
                int i2 = ke0.e0;
                if (i2 > 0) {
                    int[] iArr = ke0.g0;
                    int i3 = i2 - 1;
                    iArr[i3] = iArr[i3] + 1;
                }
                return be0;
            }
            throw new IllegalStateException("Unexpected " + ie0S0 + " when reading a JsonElement.");
        }
        int iOrdinal = he0.s0().ordinal();
        if (iOrdinal == 0) {
            C8664wE0 c8664wE0 = new C8664wE0();
            he0.c();
            while (he0.H()) {
                c8664wE0.m(read(he0));
            }
            he0.w();
            return c8664wE0;
        }
        if (iOrdinal == 2) {
            EE0 ee0 = new EE0();
            he0.d();
            while (he0.H()) {
                ee0.m(he0.V(), read(he0));
            }
            he0.y();
            return ee0;
        }
        if (iOrdinal == 5) {
            return new GE0(he0.g0());
        }
        if (iOrdinal == 6) {
            return new GE0(new ZI0(he0.g0()));
        }
        if (iOrdinal == 7) {
            return new GE0(Boolean.valueOf(he0.Q()));
        }
        if (iOrdinal == 8) {
            he0.c0();
            return DE0.O;
        }
        throw new IllegalArgumentException();
    }
}
