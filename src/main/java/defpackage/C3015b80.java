package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: b80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3015b80 {
    public final V20 a;
    public final X2 b;
    public final C4420gO1 c;
    public final C8289uq0 d;
    public C9220yJ0 e;
    public C4523gm f;
    public int g;
    public int h;
    public int i;
    public SW1 j;

    public C3015b80(V20 v20, X2 x2, C4420gO1 c4420gO1) {
        C8289uq0 c8289uq0 = C8289uq0.f0;
        this.a = v20;
        this.b = x2;
        this.c = c4420gO1;
        this.d = c8289uq0;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:139:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:142:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:144:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:153:0x0340  */
    /* JADX WARN: Code duplicated, block: B:154:0x0353  */
    /* JADX WARN: Code duplicated, block: B:193:0x032c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0354 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x03c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x029a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:63:0x010a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0120  */
    /* JADX WARN: Code duplicated, block: B:70:0x0131  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:73:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0148  */
    /* JADX WARN: Code duplicated, block: B:90:0x01aa  */
    public final C5490kO1 a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        SW1 sw1;
        C9220yJ0 c9220yJ0;
        C4523gm c4523gm;
        ArrayList arrayList;
        C9220yJ0 c9220yJ1;
        boolean z3;
        X2 x2;
        Proxy proxy;
        String hostName;
        int port;
        List listSingletonList;
        boolean zContains;
        X2 x3;
        Proxy proxy2;
        URI uriG;
        List<Proxy> listSelect;
        List listL;
        C5490kO1 c5490kO1;
        RF0 rf0;
        Socket socketK;
        while (!this.c.d0) {
            C5490kO1 c5490kO2 = this.c.X;
            if (c5490kO2 != null) {
                synchronized (c5490kO2) {
                    if (!c5490kO2.j) {
                        C5354jt0 c5354jt0 = c5490kO2.b.a.i;
                        C5354jt0 c5354jt1 = this.b.i;
                        socketK = !(c5354jt0.e == c5354jt1.e && AbstractC2894ag3.b(c5354jt0.d, c5354jt1.d)) ? this.c.k() : null;
                    }
                }
                if (this.c.X == null) {
                    if (socketK != null) {
                        AbstractC5471kJ2.e(socketK);
                    }
                    this.d.getClass();
                    this.g = 0;
                    this.h = 0;
                    this.i = 0;
                    if (this.a.a(this.b, this.c, null, false)) {
                        c5490kO2 = this.c.X;
                        this.d.getClass();
                    } else {
                        sw1 = this.j;
                        try {
                            if (sw1 != null) {
                                this.j = null;
                            } else {
                                c9220yJ0 = this.e;
                                if (c9220yJ0 == null && c9220yJ0.a()) {
                                    C9220yJ0 c9220yJ2 = this.e;
                                    if (!c9220yJ2.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    int i5 = c9220yJ2.b;
                                    c9220yJ2.b = i5 + 1;
                                    sw1 = (SW1) c9220yJ2.a.get(i5);
                                } else {
                                    c4523gm = this.f;
                                    if (c4523gm == null) {
                                        x3 = this.b;
                                        RF0 rf1 = this.c.O.q0;
                                        C8289uq0 c8289uq0 = this.d;
                                        c4523gm = new C4523gm();
                                        c4523gm.O = x3;
                                        c4523gm.Q = rf1;
                                        c4523gm.R = c8289uq0;
                                        Q50 q50 = Q50.O;
                                        c4523gm.S = q50;
                                        c4523gm.T = q50;
                                        c4523gm.U = new ArrayList();
                                        proxy2 = x3.g;
                                        if (proxy2 != null) {
                                            listL = Collections.singletonList(proxy2);
                                        } else {
                                            uriG = x3.i.g();
                                            if (uriG.getHost() == null) {
                                                listL = AbstractC5471kJ2.l(Proxy.NO_PROXY);
                                            } else {
                                                listSelect = x3.h.select(uriG);
                                                if (listSelect != null || listSelect.isEmpty()) {
                                                    listL = AbstractC5471kJ2.l(Proxy.NO_PROXY);
                                                } else {
                                                    listL = AbstractC5471kJ2.x(listSelect);
                                                }
                                            }
                                        }
                                        c4523gm.S = listL;
                                        c4523gm.P = 0;
                                        this.f = c4523gm;
                                    }
                                    if (c4523gm.b()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (c4523gm.P < ((List) c4523gm.S).size()) {
                                        if (c4523gm.P < ((List) c4523gm.S).size()) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        x2 = (X2) c4523gm.O;
                                        if (z3) {
                                            throw new SocketException("No route to " + x2.i.d + "; exhausted proxy configurations: " + ((List) c4523gm.S));
                                        }
                                        List list = (List) c4523gm.S;
                                        int i6 = c4523gm.P;
                                        c4523gm.P = i6 + 1;
                                        proxy = (Proxy) list.get(i6);
                                        ArrayList arrayList2 = new ArrayList();
                                        c4523gm.T = arrayList2;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            C5354jt0 c5354jt2 = x2.i;
                                            hostName = c5354jt2.d;
                                            port = c5354jt2.e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            InetAddress address = inetSocketAddress.getAddress();
                                            hostName = address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList2.add(InetSocketAddress.createUnresolved(hostName, port));
                                        } else {
                                            if (AbstractC5471kJ2.f.e(hostName)) {
                                                listSingletonList = Collections.singletonList(InetAddress.getByName(hostName));
                                            } else {
                                                ((C8289uq0) c4523gm.R).getClass();
                                                x2.a.getClass();
                                                try {
                                                    List listQ = AbstractC0450Ei.Q(InetAddress.getAllByName(hostName));
                                                    if (listQ.isEmpty()) {
                                                        throw new UnknownHostException(x2.a + " returned no addresses for " + hostName);
                                                    }
                                                    listSingletonList = listQ;
                                                } catch (NullPointerException e) {
                                                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostName));
                                                    unknownHostException.initCause(e);
                                                    throw unknownHostException;
                                                }
                                            }
                                            Iterator it = listSingletonList.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = ((List) c4523gm.T).iterator();
                                        while (it2.hasNext()) {
                                            SW1 sw2 = new SW1((X2) c4523gm.O, proxy, (InetSocketAddress) it2.next());
                                            RF0 rf2 = (RF0) c4523gm.Q;
                                            synchronized (rf2) {
                                                zContains = ((LinkedHashSet) rf2.P).contains(sw2);
                                            }
                                            if (zContains) {
                                                ((ArrayList) c4523gm.U).add(sw2);
                                            } else {
                                                arrayList.add(sw2);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        AbstractC8159uM.u((ArrayList) c4523gm.U, arrayList);
                                        ((ArrayList) c4523gm.U).clear();
                                    }
                                    c9220yJ1 = new C9220yJ0(arrayList);
                                    this.e = c9220yJ1;
                                    if (!this.c.d0) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.a.a(this.b, this.c, arrayList, false)) {
                                        c5490kO2 = this.c.X;
                                        this.d.getClass();
                                    } else {
                                        if (c9220yJ1.a()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i7 = c9220yJ1.b;
                                        c9220yJ1.b = i7 + 1;
                                        sw1 = (SW1) arrayList.get(i7);
                                        c5490kO1 = new C5490kO1(sw1);
                                        this.c.f0 = c5490kO1;
                                        c5490kO1.c(i, i2, i3, i4, z, this.c, this.d);
                                        this.c.f0 = null;
                                        rf0 = this.c.O.q0;
                                        synchronized (rf0) {
                                            ((LinkedHashSet) rf0.P).remove(sw1);
                                        }
                                        if (this.a.a(this.b, this.c, arrayList, true)) {
                                            C5490kO1 c5490kO3 = this.c.X;
                                            this.j = sw1;
                                            AbstractC5471kJ2.e(c5490kO1.d);
                                            this.d.getClass();
                                            c5490kO2 = c5490kO3;
                                        } else {
                                            synchronized (c5490kO1) {
                                                V20 v20 = this.a;
                                                v20.getClass();
                                                byte[] bArr = AbstractC5471kJ2.a;
                                                ((ConcurrentLinkedQueue) v20.e).add(c5490kO1);
                                                ((C2584Yv2) v20.c).c((C2154Us0) v20.d, 0L);
                                                this.c.b(c5490kO1);
                                            }
                                            this.d.getClass();
                                            c5490kO2 = c5490kO1;
                                        }
                                    }
                                }
                            }
                            c5490kO1.c(i, i2, i3, i4, z, this.c, this.d);
                            this.c.f0 = null;
                            rf0 = this.c.O.q0;
                            synchronized (rf0) {
                                ((LinkedHashSet) rf0.P).remove(sw1);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    C5490kO1 c5490kO4 = this.c.X;
                                    this.j = sw1;
                                    AbstractC5471kJ2.e(c5490kO1.d);
                                    this.d.getClass();
                                    c5490kO2 = c5490kO4;
                                } else {
                                    synchronized (c5490kO1) {
                                        V20 v21 = this.a;
                                        v21.getClass();
                                        byte[] bArr2 = AbstractC5471kJ2.a;
                                        ((ConcurrentLinkedQueue) v21.e).add(c5490kO1);
                                        ((C2584Yv2) v21.c).c((C2154Us0) v21.d, 0L);
                                        this.c.b(c5490kO1);
                                        this.d.getClass();
                                        c5490kO2 = c5490kO1;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            this.c.f0 = null;
                            throw th;
                        }
                        arrayList = null;
                        c5490kO1 = new C5490kO1(sw1);
                        this.c.f0 = c5490kO1;
                    }
                } else if (socketK != null) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            } else {
                this.g = 0;
                this.h = 0;
                this.i = 0;
                if (this.a.a(this.b, this.c, null, false)) {
                    c5490kO2 = this.c.X;
                    this.d.getClass();
                } else {
                    sw1 = this.j;
                    if (sw1 != null) {
                        this.j = null;
                    } else {
                        c9220yJ0 = this.e;
                        if (c9220yJ0 == null) {
                        }
                        c4523gm = this.f;
                        if (c4523gm == null) {
                            x3 = this.b;
                            RF0 rf3 = this.c.O.q0;
                            C8289uq0 c8289uq1 = this.d;
                            c4523gm = new C4523gm();
                            c4523gm.O = x3;
                            c4523gm.Q = rf3;
                            c4523gm.R = c8289uq1;
                            Q50 q51 = Q50.O;
                            c4523gm.S = q51;
                            c4523gm.T = q51;
                            c4523gm.U = new ArrayList();
                            proxy2 = x3.g;
                            if (proxy2 != null) {
                                listL = Collections.singletonList(proxy2);
                            } else {
                                uriG = x3.i.g();
                                if (uriG.getHost() == null) {
                                    listL = AbstractC5471kJ2.l(Proxy.NO_PROXY);
                                } else {
                                    listSelect = x3.h.select(uriG);
                                    if (listSelect != null) {
                                        listL = AbstractC5471kJ2.l(Proxy.NO_PROXY);
                                    } else {
                                        listL = AbstractC5471kJ2.l(Proxy.NO_PROXY);
                                    }
                                }
                            }
                            c4523gm.S = listL;
                            c4523gm.P = 0;
                            this.f = c4523gm;
                        }
                        if (c4523gm.b()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (c4523gm.P < ((List) c4523gm.S).size()) {
                            if (c4523gm.P < ((List) c4523gm.S).size()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            x2 = (X2) c4523gm.O;
                            if (z3) {
                                throw new SocketException("No route to " + x2.i.d + "; exhausted proxy configurations: " + ((List) c4523gm.S));
                            }
                            List list2 = (List) c4523gm.S;
                            int i8 = c4523gm.P;
                            c4523gm.P = i8 + 1;
                            proxy = (Proxy) list2.get(i8);
                            ArrayList arrayList3 = new ArrayList();
                            c4523gm.T = arrayList3;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                C5354jt0 c5354jt3 = x2.i;
                                hostName = c5354jt3.d;
                                port = c5354jt3.e;
                            } else {
                                C5354jt0 c5354jt4 = x2.i;
                                hostName = c5354jt4.d;
                                port = c5354jt4.e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            AbstractC8159uM.u((ArrayList) c4523gm.U, arrayList);
                            ((ArrayList) c4523gm.U).clear();
                        }
                        c9220yJ1 = new C9220yJ0(arrayList);
                        this.e = c9220yJ1;
                        if (!this.c.d0) {
                            throw new IOException("Canceled");
                        }
                        if (this.a.a(this.b, this.c, arrayList, false)) {
                            c5490kO2 = this.c.X;
                            this.d.getClass();
                        } else {
                            if (c9220yJ1.a()) {
                                throw new NoSuchElementException();
                            }
                            int i9 = c9220yJ1.b;
                            c9220yJ1.b = i9 + 1;
                            sw1 = (SW1) arrayList.get(i9);
                            c5490kO1 = new C5490kO1(sw1);
                            this.c.f0 = c5490kO1;
                            c5490kO1.c(i, i2, i3, i4, z, this.c, this.d);
                            this.c.f0 = null;
                            rf0 = this.c.O.q0;
                            synchronized (rf0) {
                                ((LinkedHashSet) rf0.P).remove(sw1);
                                if (this.a.a(this.b, this.c, arrayList, true)) {
                                    C5490kO1 c5490kO5 = this.c.X;
                                    this.j = sw1;
                                    AbstractC5471kJ2.e(c5490kO1.d);
                                    this.d.getClass();
                                    c5490kO2 = c5490kO5;
                                } else {
                                    synchronized (c5490kO1) {
                                        V20 v22 = this.a;
                                        v22.getClass();
                                        byte[] bArr3 = AbstractC5471kJ2.a;
                                        ((ConcurrentLinkedQueue) v22.e).add(c5490kO1);
                                        ((C2584Yv2) v22.c).c((C2154Us0) v22.d, 0L);
                                        this.c.b(c5490kO1);
                                        this.d.getClass();
                                        c5490kO2 = c5490kO1;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    c5490kO1 = new C5490kO1(sw1);
                    this.c.f0 = c5490kO1;
                    c5490kO1.c(i, i2, i3, i4, z, this.c, this.d);
                    this.c.f0 = null;
                    rf0 = this.c.O.q0;
                    synchronized (rf0) {
                        ((LinkedHashSet) rf0.P).remove(sw1);
                        if (this.a.a(this.b, this.c, arrayList, true)) {
                            C5490kO1 c5490kO6 = this.c.X;
                            this.j = sw1;
                            AbstractC5471kJ2.e(c5490kO1.d);
                            this.d.getClass();
                            c5490kO2 = c5490kO6;
                        } else {
                            synchronized (c5490kO1) {
                                V20 v23 = this.a;
                                v23.getClass();
                                byte[] bArr4 = AbstractC5471kJ2.a;
                                ((ConcurrentLinkedQueue) v23.e).add(c5490kO1);
                                ((C2584Yv2) v23.c).c((C2154Us0) v23.d, 0L);
                                this.c.b(c5490kO1);
                                this.d.getClass();
                                c5490kO2 = c5490kO1;
                            }
                        }
                    }
                }
            }
            if (c5490kO2.i(z2)) {
                return c5490kO2;
            }
            c5490kO2.k();
            if (this.j == null) {
                C9220yJ0 c9220yJ3 = this.e;
                if (c9220yJ3 != null ? c9220yJ3.a() : true) {
                    continue;
                } else {
                    C4523gm c4523gm2 = this.f;
                    if (!(c4523gm2 != null ? c4523gm2.b() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final void b(IOException iOException) {
        this.j = null;
        if ((iOException instanceof C4262fn2) && ((C4262fn2) iOException).O == 8) {
            this.g++;
        } else if (iOException instanceof WQ) {
            this.h++;
        } else {
            this.i++;
        }
    }
}
