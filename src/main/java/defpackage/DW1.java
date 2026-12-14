package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class DW1 implements InterfaceC2036To2, InterfaceC1932So2 {
    public static final TreeMap W = new TreeMap();
    public final int O;
    public volatile String P;
    public final long[] Q;
    public final double[] R;
    public final String[] S;
    public final byte[][] T;
    public final int[] U;
    public int V;

    public DW1(int i) {
        this.O = i;
        int i2 = i + 1;
        this.U = new int[i2];
        this.Q = new long[i2];
        this.R = new double[i2];
        this.S = new String[i2];
        this.T = new byte[i2][];
    }

    public static final DW1 g(int i, String str) {
        TreeMap treeMap = W;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry == null) {
                DW1 dw1 = new DW1(i);
                dw1.P = str;
                dw1.V = i;
                return dw1;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            DW1 dw2 = (DW1) entryCeilingEntry.getValue();
            dw2.P = str;
            dw2.V = i;
            return dw2;
        }
    }

    @Override // defpackage.InterfaceC1932So2
    public final void A(int i) {
        this.U[i] = 1;
    }

    @Override // defpackage.InterfaceC1932So2
    public final void D(int i, double d) {
        this.U[i] = 3;
        this.R[i] = d;
    }

    @Override // defpackage.InterfaceC1932So2
    public final void b0(int i, long j) {
        this.U[i] = 2;
        this.Q[i] = j;
    }

    @Override // defpackage.InterfaceC2036To2
    public final String c() {
        String str = this.P;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.InterfaceC2036To2
    public final void d(InterfaceC1932So2 interfaceC1932So2) {
        int i = this.V;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.U[i2];
            if (i3 == 1) {
                interfaceC1932So2.A(i2);
            } else if (i3 == 2) {
                interfaceC1932So2.b0(i2, this.Q[i2]);
            } else if (i3 == 3) {
                interfaceC1932So2.D(i2, this.R[i2]);
            } else if (i3 == 4) {
                String str = this.S[i2];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                interfaceC1932So2.q(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.T[i2];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                interfaceC1932So2.h0(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.InterfaceC1932So2
    public final void h0(int i, byte[] bArr) {
        this.U[i] = 5;
        this.T[i] = bArr;
    }

    public final void m() {
        TreeMap treeMap = W;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.O), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // defpackage.InterfaceC1932So2
    public final void q(int i, String str) {
        this.U[i] = 4;
        this.S[i] = str;
    }
}
