package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: at0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2946at0 implements Closeable {
    public static final Logger S = Logger.getLogger(AbstractC1115Ks0.class.getName());
    public final InterfaceC2469Xt O;
    public final boolean P;
    public final C2674Zs0 Q;
    public final C9369ys0 R;

    public C2946at0(InterfaceC2469Xt interfaceC2469Xt, boolean z) {
        this.O = interfaceC2469Xt;
        this.P = z;
        C2674Zs0 c2674Zs0 = new C2674Zs0(interfaceC2469Xt);
        this.Q = c2674Zs0;
        this.R = new C9369ys0(c2674Zs0);
    }

    public final boolean c(boolean z, C1738Qs0 c1738Qs0) throws IOException {
        int i;
        int i2;
        Object[] array;
        int i3 = 0;
        try {
            this.O.i0(9L);
            int iT = AbstractC5471kJ2.t(this.O);
            if (iT > 16384) {
                throw new IOException(AbstractC6494o8.j("FRAME_SIZE_ERROR: ", iT));
            }
            int i4 = this.O.readByte() & 255;
            byte b = this.O.readByte();
            int i5 = b & 255;
            int i6 = this.O.readInt();
            int i7 = Integer.MAX_VALUE & i6;
            Logger logger = S;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(AbstractC1115Ks0.a(true, i7, iT, i4, i5));
            }
            if (z && i4 != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = AbstractC1115Ks0.b;
                sb.append(i4 < strArr.length ? strArr[i4] : AbstractC5471kJ2.i("0x%02x", Integer.valueOf(i4)));
                throw new IOException(sb.toString());
            }
            switch (i4) {
                case 0:
                    g(c1738Qs0, iT, i5, i7);
                    return true;
                case 1:
                    w(c1738Qs0, iT, i5, i7);
                    return true;
                case 2:
                    if (iT != 5) {
                        throw new IOException(AbstractC1329Mu.g("TYPE_PRIORITY length: ", iT, " != 5"));
                    }
                    if (i7 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    InterfaceC2469Xt interfaceC2469Xt = this.O;
                    interfaceC2469Xt.readInt();
                    interfaceC2469Xt.readByte();
                    c1738Qs0.getClass();
                    return true;
                case 3:
                    if (iT != 4) {
                        throw new IOException(AbstractC1329Mu.g("TYPE_RST_STREAM length: ", iT, " != 4"));
                    }
                    if (i7 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int i8 = this.O.readInt();
                    int[] iArrD = AbstractC0094Ax.D(14);
                    int length = iArrD.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length) {
                            int i10 = iArrD[i9];
                            if (AbstractC0094Ax.C(i10) == i8) {
                                i = i10;
                            } else {
                                i9++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    if (i == 0) {
                        throw new IOException(AbstractC6494o8.j("TYPE_RST_STREAM unexpected error code: ", i8));
                    }
                    C2466Xs0 c2466Xs0 = c1738Qs0.P;
                    c2466Xs0.getClass();
                    if (i7 != 0 && (i6 & 1) == 0) {
                        i3 = 1;
                    }
                    if (i3 != 0) {
                        c2466Xs0.X.c(new C2050Ts0(c2466Xs0.R + '[' + i7 + "] onReset", c2466Xs0, i7, i), 0L);
                        return true;
                    }
                    C4016et0 c4016et0M = c2466Xs0.m(i7);
                    if (c4016et0M == null) {
                        return true;
                    }
                    synchronized (c4016et0M) {
                        if (c4016et0M.m == 0) {
                            c4016et0M.m = i;
                            c4016et0M.notifyAll();
                        }
                        break;
                    }
                    return true;
                case 4:
                    if (i7 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((b & 1) != 0) {
                        if (iT == 0) {
                            return true;
                        }
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    if (iT % 6 != 0) {
                        throw new IOException(AbstractC6494o8.j("TYPE_SETTINGS length % 6 != 0: ", iT));
                    }
                    E52 e52 = new E52();
                    XB0 xb0N = AbstractC9316yf3.n(AbstractC9316yf3.o(0, iT), 6);
                    int i11 = xb0N.O;
                    int i12 = xb0N.P;
                    int i13 = xb0N.Q;
                    if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                        while (true) {
                            InterfaceC2469Xt interfaceC2469Xt2 = this.O;
                            short s = interfaceC2469Xt2.readShort();
                            byte[] bArr = AbstractC5471kJ2.a;
                            int i14 = s & 65535;
                            int i15 = interfaceC2469Xt2.readInt();
                            if (i14 != 2) {
                                if (i14 == 3) {
                                    i14 = 4;
                                } else if (i14 == 4) {
                                    if (i15 < 0) {
                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    }
                                    i14 = 7;
                                } else if (i14 == 5 && (i15 < 16384 || i15 > 16777215)) {
                                    throw new IOException(AbstractC6494o8.j("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", i15));
                                }
                            } else if (i15 != 0 && i15 != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            e52.b(i14, i15);
                            if (i11 != i12) {
                                i11 += i13;
                            }
                        }
                    }
                    C2466Xs0 c2466Xs1 = c1738Qs0.P;
                    c2466Xs1.W.c(new C1634Ps0(NK.h(new StringBuilder(), c2466Xs1.R, " applyAndAckSettings"), c1738Qs0, e52), 0L);
                    return true;
                case 5:
                    y(c1738Qs0, iT, i5, i7);
                    return true;
                case 6:
                    if (iT != 8) {
                        throw new IOException(AbstractC6494o8.j("TYPE_PING length != 8: ", iT));
                    }
                    if (i7 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int i16 = this.O.readInt();
                    int i17 = this.O.readInt();
                    if ((b & 1) == 0) {
                        c1738Qs0.P.W.c(new C1530Os0(NK.h(new StringBuilder(), c1738Qs0.P.R, " ping"), c1738Qs0.P, i16, i17, 0), 0L);
                        return true;
                    }
                    C2466Xs0 c2466Xs2 = c1738Qs0.P;
                    synchronized (c2466Xs2) {
                        try {
                            if (i16 == 1) {
                                c2466Xs2.b0++;
                            } else if (i16 == 2) {
                                c2466Xs2.d0++;
                            } else if (i16 == 3) {
                                c2466Xs2.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 7:
                    if (iT < 8) {
                        throw new IOException(AbstractC6494o8.j("TYPE_GOAWAY length < 8: ", iT));
                    }
                    if (i7 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int i18 = this.O.readInt();
                    int i19 = this.O.readInt();
                    int i20 = iT - 8;
                    int[] iArrD2 = AbstractC0094Ax.D(14);
                    int length2 = iArrD2.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 < length2) {
                            i2 = iArrD2[i21];
                            if (AbstractC0094Ax.C(i2) != i19) {
                                i21++;
                            }
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 == 0) {
                        throw new IOException(AbstractC6494o8.j("TYPE_GOAWAY unexpected error code: ", i19));
                    }
                    C1849Ru c1849RuO = C1849Ru.R;
                    if (i20 > 0) {
                        c1849RuO = this.O.o(i20);
                    }
                    c1849RuO.d();
                    C2466Xs0 c2466Xs3 = c1738Qs0.P;
                    synchronized (c2466Xs3) {
                        array = c2466Xs3.Q.values().toArray(new C4016et0[0]);
                        c2466Xs3.U = true;
                    }
                    C4016et0[] c4016et0Arr = (C4016et0[]) array;
                    int length3 = c4016et0Arr.length;
                    while (i3 < length3) {
                        C4016et0 c4016et0 = c4016et0Arr[i3];
                        if (c4016et0.a > i18 && c4016et0.g()) {
                            synchronized (c4016et0) {
                                if (c4016et0.m == 0) {
                                    c4016et0.m = 8;
                                    c4016et0.notifyAll();
                                }
                                break;
                            }
                            c1738Qs0.P.m(c4016et0.a);
                        }
                        i3++;
                    }
                    return true;
                case 8:
                    if (iT != 4) {
                        throw new IOException(AbstractC6494o8.j("TYPE_WINDOW_UPDATE length !=4: ", iT));
                    }
                    long j = ((long) this.O.readInt()) & 2147483647L;
                    if (j == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i7 == 0) {
                        C2466Xs0 c2466Xs4 = c1738Qs0.P;
                        synchronized (c2466Xs4) {
                            c2466Xs4.k0 += j;
                            c2466Xs4.notifyAll();
                        }
                        return true;
                    }
                    C4016et0 c4016et0G = c1738Qs0.P.g(i7);
                    if (c4016et0G == null) {
                        return true;
                    }
                    synchronized (c4016et0G) {
                        c4016et0G.f += j;
                        if (j > 0) {
                            c4016et0G.notifyAll();
                        }
                        break;
                    }
                    return true;
                default:
                    this.O.r(iT);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.O.close();
    }

    public final void d(C1738Qs0 c1738Qs0) throws IOException {
        if (this.P) {
            if (!c(true, c1738Qs0)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        C1849Ru c1849Ru = AbstractC1115Ks0.a;
        C1849Ru c1849RuO = this.O.o(c1849Ru.O.length);
        Level level = Level.FINE;
        Logger logger = S;
        if (logger.isLoggable(level)) {
            logger.fine(AbstractC5471kJ2.i("<< CONNECTION " + c1849RuO.e(), new Object[0]));
        }
        if (!c1849Ru.equals(c1849RuO)) {
            throw new IOException("Expected a connection header but was ".concat(c1849RuO.p()));
        }
    }

    public final void g(C1738Qs0 c1738Qs0, int i, int i2, int i3) throws IOException {
        int i4;
        C4016et0 c4016et0;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i2 & 8) != 0) {
            byte b = this.O.readByte();
            byte[] bArr = AbstractC5471kJ2.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int iE = Cc3.e(i, i2, i4);
        InterfaceC2469Xt interfaceC2469Xt = this.O;
        c1738Qs0.P.getClass();
        long j = 0;
        if (i3 != 0 && (i3 & 1) == 0) {
            C2466Xs0 c2466Xs0 = c1738Qs0.P;
            c2466Xs0.getClass();
            C0702Gt c0702Gt = new C0702Gt();
            long j2 = iE;
            interfaceC2469Xt.i0(j2);
            interfaceC2469Xt.X(c0702Gt, j2);
            c2466Xs0.X.c(new C1842Rs0(c2466Xs0.R + '[' + i3 + "] onData", c2466Xs0, i3, c0702Gt, iE, z3), 0L);
        } else {
            C4016et0 c4016et0G = c1738Qs0.P.g(i3);
            if (c4016et0G == null) {
                c1738Qs0.P.F(i3, 2);
                long j3 = iE;
                c1738Qs0.P.y(j3);
                interfaceC2469Xt.r(j3);
            } else {
                byte[] bArr2 = AbstractC5471kJ2.a;
                C3481ct0 c3481ct0 = c4016et0G.i;
                long j4 = iE;
                c3481ct0.getClass();
                long j5 = j4;
                while (true) {
                    if (j5 <= j) {
                        c4016et0 = c4016et0G;
                        byte[] bArr3 = AbstractC5471kJ2.a;
                        c3481ct0.T.b.y(j4);
                        break;
                    }
                    synchronized (c3481ct0.T) {
                        z = c3481ct0.P;
                        c4016et0 = c4016et0G;
                        z2 = c3481ct0.R.P + j5 > c3481ct0.O;
                    }
                    if (z2) {
                        interfaceC2469Xt.r(j5);
                        c3481ct0.T.e(4);
                        break;
                    }
                    if (z) {
                        interfaceC2469Xt.r(j5);
                        break;
                    }
                    long jX = interfaceC2469Xt.X(c3481ct0.Q, j5);
                    if (jX == -1) {
                        throw new EOFException();
                    }
                    j5 -= jX;
                    C4016et0 c4016et1 = c3481ct0.T;
                    synchronized (c4016et1) {
                        try {
                            if (c3481ct0.S) {
                                c3481ct0.Q.c();
                                j = 0;
                            } else {
                                C0702Gt c0702Gt2 = c3481ct0.R;
                                j = 0;
                                boolean z4 = c0702Gt2.P == 0;
                                c0702Gt2.S(c3481ct0.Q);
                                if (z4) {
                                    c4016et1.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c4016et0G = c4016et0;
                }
                if (z3) {
                    c4016et0.i(AbstractC5471kJ2.b, true);
                }
            }
        }
        this.O.r(i4);
    }

    public final List m(int i, int i2, int i3, int i4) throws IOException {
        C2674Zs0 c2674Zs0 = this.Q;
        c2674Zs0.S = i;
        c2674Zs0.P = i;
        c2674Zs0.T = i2;
        c2674Zs0.Q = i3;
        c2674Zs0.R = i4;
        while (true) {
            C9369ys0 c9369ys0 = this.R;
            C3349cO1 c3349cO1 = (C3349cO1) c9369ys0.g;
            boolean zI = c3349cO1.I();
            ArrayList arrayList = (ArrayList) c9369ys0.f;
            if (zI) {
                List listQ0 = AbstractC6552oM.q0(arrayList);
                arrayList.clear();
                return listQ0;
            }
            byte b = c3349cO1.readByte();
            byte[] bArr = AbstractC5471kJ2.a;
            int i5 = b & 255;
            if (i5 == 128) {
                throw new IOException("index == 0");
            }
            if ((b & 128) == 128) {
                int iG = c9369ys0.g(i5, 127);
                int i6 = iG - 1;
                if (i6 >= 0) {
                    C2454Xp0[] c2454Xp0Arr = AbstractC0075As0.a;
                    if (i6 <= c2454Xp0Arr.length - 1) {
                        arrayList.add(c2454Xp0Arr[i6]);
                    }
                }
                int length = c9369ys0.c + 1 + (i6 - AbstractC0075As0.a.length);
                if (length >= 0) {
                    C2454Xp0[] c2454Xp0Arr2 = (C2454Xp0[]) c9369ys0.h;
                    if (length < c2454Xp0Arr2.length) {
                        arrayList.add(c2454Xp0Arr2[length]);
                    }
                }
                throw new IOException(AbstractC6494o8.j("Header index too large ", iG));
            }
            if (i5 == 64) {
                C2454Xp0[] c2454Xp0Arr3 = AbstractC0075As0.a;
                C1849Ru c1849RuF = c9369ys0.f();
                AbstractC0075As0.a(c1849RuF);
                c9369ys0.d(new C2454Xp0(c1849RuF, c9369ys0.f()));
            } else if ((b & 64) == 64) {
                c9369ys0.d(new C2454Xp0(c9369ys0.c(c9369ys0.g(i5, 63) - 1), c9369ys0.f()));
            } else if ((b & 32) == 32) {
                int iG2 = c9369ys0.g(i5, 31);
                c9369ys0.b = iG2;
                if (iG2 < 0 || iG2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + c9369ys0.b);
                }
                int i7 = c9369ys0.e;
                if (iG2 < i7) {
                    if (iG2 == 0) {
                        AbstractC0450Ei.y((C2454Xp0[]) c9369ys0.h, null);
                        c9369ys0.c = ((C2454Xp0[]) c9369ys0.h).length - 1;
                        c9369ys0.d = 0;
                        c9369ys0.e = 0;
                    } else {
                        c9369ys0.a(i7 - iG2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                C2454Xp0[] c2454Xp0Arr4 = AbstractC0075As0.a;
                C1849Ru c1849RuF2 = c9369ys0.f();
                AbstractC0075As0.a(c1849RuF2);
                arrayList.add(new C2454Xp0(c1849RuF2, c9369ys0.f()));
            } else {
                arrayList.add(new C2454Xp0(c9369ys0.c(c9369ys0.g(i5, 15) - 1), c9369ys0.f()));
            }
        }
    }

    public final void w(C1738Qs0 c1738Qs0, int i, int i2, int i3) throws IOException {
        int i4;
        int i5 = 1;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = false;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b = this.O.readByte();
            byte[] bArr = AbstractC5471kJ2.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            InterfaceC2469Xt interfaceC2469Xt = this.O;
            interfaceC2469Xt.readInt();
            interfaceC2469Xt.readByte();
            byte[] bArr2 = AbstractC5471kJ2.a;
            c1738Qs0.getClass();
            i -= 5;
        }
        List listM = m(Cc3.e(i, i2, i4), i4, i2, i3);
        c1738Qs0.P.getClass();
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            C2466Xs0 c2466Xs0 = c1738Qs0.P;
            c2466Xs0.X.c(new C1946Ss0(c2466Xs0.R + '[' + i3 + "] onHeaders", c2466Xs0, i3, listM, z2), 0L);
            return;
        }
        C2466Xs0 c2466Xs1 = c1738Qs0.P;
        synchronized (c2466Xs1) {
            C4016et0 c4016et0G = c2466Xs1.g(i3);
            if (c4016et0G != null) {
                c4016et0G.i(AbstractC5471kJ2.v(listM), z2);
                return;
            }
            if (c2466Xs1.U) {
                return;
            }
            if (i3 <= c2466Xs1.S) {
                return;
            }
            if (i3 % 2 == c2466Xs1.T % 2) {
                return;
            }
            C4016et0 c4016et0 = new C4016et0(i3, c2466Xs1, false, z2, AbstractC5471kJ2.v(listM));
            c2466Xs1.S = i3;
            c2466Xs1.Q.put(Integer.valueOf(i3), c4016et0);
            c2466Xs1.V.f().c(new C1426Ns0(c2466Xs1.R + '[' + i3 + "] onStream", c2466Xs1, c4016et0, i5), 0L);
        }
    }

    public final void y(C1738Qs0 c1738Qs0, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i2 & 8) != 0) {
            byte b = this.O.readByte();
            byte[] bArr = AbstractC5471kJ2.a;
            i4 = b & 255;
        } else {
            i4 = 0;
        }
        int i5 = this.O.readInt() & Reader.READ_DONE;
        List listM = m(Cc3.e(i - 4, i2, i4), i4, i2, i3);
        C2466Xs0 c2466Xs0 = c1738Qs0.P;
        synchronized (c2466Xs0) {
            if (c2466Xs0.o0.contains(Integer.valueOf(i5))) {
                c2466Xs0.F(i5, 2);
                return;
            }
            c2466Xs0.o0.add(Integer.valueOf(i5));
            c2466Xs0.X.c(new C1946Ss0(c2466Xs0.R + '[' + i5 + "] onRequest", c2466Xs0, i5, listM), 0L);
        }
    }
}
