package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class KS2 implements Closeable {
    public final InterfaceC2469Xt O;
    public final JS2 P;
    public final boolean Q;
    public final boolean R;
    public boolean S;
    public int T;
    public long U;
    public boolean V;
    public boolean W;
    public boolean X;
    public C0544Ff1 a0;
    public final C0702Gt Y = new C0702Gt();
    public final C0702Gt Z = new C0702Gt();
    public final byte[] b0 = null;

    public KS2(C3349cO1 c3349cO1, C7098qO1 c7098qO1, boolean z, boolean z2) {
        this.O = c3349cO1;
        this.P = c7098qO1;
        this.Q = z;
        this.R = z2;
    }

    public final void c() throws ProtocolException, EOFException {
        String strQ;
        short s;
        KS2 ks2;
        LS2 ls2;
        String strJ;
        long j = this.U;
        if (j > 0) {
            this.O.n0(this.Y, j);
        }
        switch (this.T) {
            case 8:
                C0702Gt c0702Gt = this.Y;
                long j2 = c0702Gt.P;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                C5222jO1 c5222jO1 = null;
                if (j2 != 0) {
                    s = c0702Gt.readShort();
                    strQ = this.Y.Q();
                    if (s < 1000 || s >= 5000) {
                        strJ = AbstractC6494o8.j("Code must be in range [1000,5000): ", s);
                    } else {
                        strJ = ((1004 > s || s >= 1007) && (1015 > s || s >= 3000)) ? null : AbstractC1329Mu.g("Code ", s, " is reserved and may not be used.");
                    }
                    if (strJ != null) {
                        throw new ProtocolException(strJ);
                    }
                } else {
                    strQ = "";
                    s = 1005;
                }
                C7098qO1 c7098qO1 = (C7098qO1) this.P;
                if (s == -1) {
                    c7098qO1.getClass();
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                synchronized (c7098qO1) {
                    if (c7098qO1.r != -1) {
                        throw new IllegalStateException("already closed".toString());
                    }
                    c7098qO1.r = s;
                    c7098qO1.s = strQ;
                    if (c7098qO1.q && c7098qO1.o.isEmpty()) {
                        C5222jO1 c5222jO2 = c7098qO1.m;
                        c7098qO1.m = null;
                        ks2 = c7098qO1.i;
                        c7098qO1.i = null;
                        ls2 = c7098qO1.j;
                        c7098qO1.j = null;
                        c7098qO1.k.e();
                        c5222jO1 = c5222jO2;
                    } else {
                        ks2 = null;
                        ls2 = null;
                    }
                }
                try {
                    c7098qO1.a.f(c7098qO1, s, strQ);
                    if (c5222jO1 != null) {
                        c7098qO1.a.e(c7098qO1, s, strQ);
                        break;
                    }
                    if (c5222jO1 != null) {
                        AbstractC5471kJ2.d(c5222jO1);
                    }
                    if (ks2 != null) {
                        AbstractC5471kJ2.d(ks2);
                    }
                    if (ls2 != null) {
                        AbstractC5471kJ2.d(ls2);
                    }
                    this.S = true;
                    return;
                } catch (Throwable th) {
                    if (c5222jO1 != null) {
                        AbstractC5471kJ2.d(c5222jO1);
                    }
                    if (ks2 != null) {
                        AbstractC5471kJ2.d(ks2);
                    }
                    if (ls2 != null) {
                        AbstractC5471kJ2.d(ls2);
                    }
                    throw th;
                }
            case 9:
                JS2 js2 = this.P;
                C0702Gt c0702Gt2 = this.Y;
                C1849Ru c1849RuO = c0702Gt2.o(c0702Gt2.P);
                C7098qO1 c7098qO2 = (C7098qO1) js2;
                synchronized (c7098qO2) {
                    try {
                        if (!c7098qO2.t && (!c7098qO2.q || !c7098qO2.o.isEmpty())) {
                            c7098qO2.n.add(c1849RuO);
                            c7098qO2.h();
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 10:
                JS2 js3 = this.P;
                C0702Gt c0702Gt3 = this.Y;
                c0702Gt3.o(c0702Gt3.P);
                C7098qO1 c7098qO3 = (C7098qO1) js3;
                synchronized (c7098qO3) {
                    c7098qO3.v++;
                    c7098qO3.w = false;
                }
                return;
            default:
                int i = this.T;
                byte[] bArr = AbstractC5471kJ2.a;
                throw new ProtocolException("Unknown control opcode: ".concat(Integer.toHexString(i)));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        C0544Ff1 c0544Ff1 = this.a0;
        if (c0544Ff1 != null) {
            c0544Ff1.close();
        }
    }

    public final void d() throws IOException {
        boolean z;
        if (this.S) {
            throw new IOException("closed");
        }
        InterfaceC2469Xt interfaceC2469Xt = this.O;
        long jH = interfaceC2469Xt.f().h();
        interfaceC2469Xt.f().b();
        try {
            byte b = interfaceC2469Xt.readByte();
            byte[] bArr = AbstractC5471kJ2.a;
            interfaceC2469Xt.f().g(jH, TimeUnit.NANOSECONDS);
            int i = b & 15;
            this.T = i;
            boolean z2 = (b & 128) != 0;
            this.V = z2;
            boolean z3 = (b & 8) != 0;
            this.W = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (b & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.Q) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.X = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b2 = interfaceC2469Xt.readByte();
            boolean z5 = (b2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = b2 & 127;
            this.U = j;
            if (j == 126) {
                this.U = interfaceC2469Xt.readShort() & 65535;
            } else if (j == 127) {
                long j2 = interfaceC2469Xt.readLong();
                this.U = j2;
                if (j2 < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.U) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.W && this.U > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                interfaceC2469Xt.readFully(this.b0);
            }
        } catch (Throwable th) {
            interfaceC2469Xt.f().g(jH, TimeUnit.NANOSECONDS);
            throw th;
        }
    }
}
