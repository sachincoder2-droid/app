package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;
import android.os.SystemClock;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: renamed from: wq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8824wq {
    public final String a;
    public final InterfaceC2245Vp b;
    public volatile BluetoothGatt d;
    public volatile boolean e;
    public volatile boolean f;
    public volatile C2020Tk2 h;
    public volatile boolean i;
    public volatile A01 j;
    public volatile C9403z01 k;
    public BluetoothGattCharacteristic m;
    public BluetoothGattCharacteristic n;
    public final C5341jq o;
    public final /* synthetic */ C0378Dq p;
    public final C2053Tt c = Og3.a(Reader.READ_DONE, 0, 6);
    public volatile long g = SystemClock.elapsedRealtime();
    public volatile String l = "";

    public C8824wq(C0378Dq c0378Dq, String str, InterfaceC2245Vp interfaceC2245Vp) {
        this.p = c0378Dq;
        this.a = str;
        this.b = interfaceC2245Vp;
        this.o = new C5341jq(this, c0378Dq);
    }

    public static final void a(C8824wq c8824wq, UUID uuid, byte[] bArr) {
        A01 a01D;
        c8824wq.getClass();
        B01 b01 = B01.a;
        if (uuid.equals(B01.g) && (a01D = B01.d(bArr)) != null) {
            c8824wq.j = a01D;
            if (c8824wq.i) {
                try {
                    InterfaceC0555Fi0 interfaceC0555Fi0 = c8824wq.p.b;
                    if (interfaceC0555Fi0 != null) {
                        interfaceC0555Fi0.j(c8824wq.a, a01D);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static EnumC3468cq j(A01 a01, boolean z) {
        if (a01.b) {
            return null;
        }
        if (z && a01.f) {
            return EnumC3468cq.X;
        }
        if (z && a01.c && !a01.d) {
            return EnumC3468cq.W;
        }
        if (z && a01.e) {
            return EnumC3468cq.a0;
        }
        return null;
    }

    public final EnumC3468cq b() {
        return this.e ? EnumC3468cq.R : EnumC3468cq.a0;
    }

    public final void c() {
        synchronized (this) {
            if (this.f) {
                return;
            }
            this.f = true;
            boolean z = this.i;
            this.i = false;
            this.e = true;
            C2020Tk2 c2020Tk2 = this.h;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            BluetoothGatt bluetoothGatt = this.d;
            if (bluetoothGatt != null) {
                this.d = null;
                try {
                    bluetoothGatt.disconnect();
                } catch (Throwable unused) {
                }
                try {
                    bluetoothGatt.close();
                } catch (Throwable unused2) {
                }
            }
            this.p.e.remove(this.a, this);
            if (z) {
                try {
                    InterfaceC0139Bi0 interfaceC0139Bi0 = this.p.c;
                    if (interfaceC0139Bi0 != null) {
                        interfaceC0139Bi0.k(this.a);
                    }
                } catch (Throwable unused3) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(byte[] bArr, InterfaceC4174fU interfaceC4174fU) {
        C5609kq c5609kq;
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        BluetoothGattCharacteristic bluetoothGattCharacteristic2;
        C8824wq c8824wq;
        C8824wq c8824wq2;
        B01 b01;
        A01 a01D;
        if (interfaceC4174fU instanceof C5609kq) {
            c5609kq = (C5609kq) interfaceC4174fU;
            int i = c5609kq.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5609kq.V = i - Integer.MIN_VALUE;
            } else {
                c5609kq = new C5609kq(this, interfaceC4174fU);
            }
        } else {
            c5609kq = new C5609kq(this, interfaceC4174fU);
        }
        Object objK = c5609kq.T;
        XU xu = XU.O;
        int i2 = c5609kq.V;
        if (i2 != 0) {
            if (i2 == 1) {
                bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) c5609kq.S;
                c8824wq = c5609kq.R;
                Gg3.i(objK);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b01 = (B01) c5609kq.S;
                c8824wq2 = c5609kq.R;
                Gg3.i(objK);
            }
            b01.getClass();
            a01D = B01.d((byte[]) objK);
            if (a01D == null) {
                return null;
            }
            c8824wq2.j = a01D;
            c8824wq2.g = SystemClock.elapsedRealtime();
            return a01D;
        }
        Gg3.i(objK);
        BluetoothGattCharacteristic bluetoothGattCharacteristic3 = this.m;
        if (bluetoothGattCharacteristic3 == null || (bluetoothGattCharacteristic = this.n) == null || !this.i) {
            return null;
        }
        c5609kq.R = this;
        c5609kq.S = bluetoothGattCharacteristic;
        c5609kq.V = 1;
        objK = k(bluetoothGattCharacteristic3, bArr, c5609kq);
        if (objK == xu) {
            return xu;
        }
        bluetoothGattCharacteristic2 = bluetoothGattCharacteristic;
        c8824wq = this;
        if (!((Boolean) objK).booleanValue()) {
            return null;
        }
        B01 b02 = B01.a;
        c5609kq.R = c8824wq;
        c5609kq.S = b02;
        c5609kq.V = 2;
        Serializable serializableH = c8824wq.h(bluetoothGattCharacteristic2, c5609kq);
        if (serializableH == xu) {
            return xu;
        }
        c8824wq2 = c8824wq;
        objK = serializableH;
        b01 = b02;
        b01.getClass();
        a01D = B01.d((byte[]) objK);
        if (a01D == null) {
            return null;
        }
        c8824wq2.j = a01D;
        c8824wq2.g = SystemClock.elapsedRealtime();
        return a01D;
    }

    public final void e() {
        while (!(this.c.r() instanceof KD)) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, InterfaceC4174fU interfaceC4174fU) {
        C6145mq c6145mq;
        boolean zWriteDescriptor;
        if (interfaceC4174fU instanceof C6145mq) {
            c6145mq = (C6145mq) interfaceC4174fU;
            int i = c6145mq.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6145mq.T = i - Integer.MIN_VALUE;
            } else {
                c6145mq = new C6145mq(this, interfaceC4174fU);
            }
        } else {
            c6145mq = new C6145mq(this, interfaceC4174fU);
        }
        Object obj = c6145mq.R;
        XU xu = XU.O;
        int i2 = c6145mq.T;
        UG2 ug2 = UG2.a;
        try {
            if (i2 == 0) {
                Gg3.i(obj);
                if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true)) {
                    return ug2;
                }
                B01 b01 = B01.a;
                BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(B01.j);
                if (descriptor == null) {
                    return ug2;
                }
                e();
                if (Build.VERSION.SDK_INT >= 33) {
                    zWriteDescriptor = bluetoothGatt.writeDescriptor(descriptor, BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE) == 0;
                } else {
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                    zWriteDescriptor = bluetoothGatt.writeDescriptor(descriptor);
                }
                if (zWriteDescriptor && !this.e) {
                    C5877lq c5877lq = new C5877lq(this, null);
                    c6145mq.T = 1;
                    if (AbstractC6885pb3.q(3000L, c5877lq, c6145mq) == xu) {
                        return xu;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (SecurityException unused) {
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x02d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x02ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:48:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x0301  */
    /* JADX WARN: Code duplicated, block: B:59:0x030d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0310  */
    /* JADX WARN: Code duplicated, block: B:63:0x0323 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v34, types: [int] */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v71, types: [int] */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x05da -> B:215:0x05eb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x030e -> B:64:0x0324). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0321 -> B:64:0x0324). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Enum g(defpackage.InterfaceC4174fU r33) {
        /*
            Method dump skipped, instruction units count: 2090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8824wq.g(fU):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v1, types: [byte[], java.io.Serializable] */
    public final Serializable h(BluetoothGattCharacteristic bluetoothGattCharacteristic, InterfaceC4174fU interfaceC4174fU) {
        C7484rq c7484rq;
        boolean characteristic;
        if (interfaceC4174fU instanceof C7484rq) {
            c7484rq = (C7484rq) interfaceC4174fU;
            int i = c7484rq.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7484rq.T = i - Integer.MIN_VALUE;
            } else {
                c7484rq = new C7484rq(this, interfaceC4174fU);
            }
        } else {
            c7484rq = new C7484rq(this, interfaceC4174fU);
        }
        Object objQ = c7484rq.R;
        XU xu = XU.O;
        int i2 = c7484rq.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            BluetoothGatt bluetoothGatt = this.d;
            if (bluetoothGatt == null) {
                return null;
            }
            e();
            if (this.e) {
                return null;
            }
            try {
                characteristic = bluetoothGatt.readCharacteristic(bluetoothGattCharacteristic);
            } catch (SecurityException unused) {
                characteristic = false;
            }
            if (!characteristic) {
                return null;
            }
            if (this.e) {
                objQ = null;
            } else {
                C7217qq c7217qq = new C7217qq(this, null, bluetoothGattCharacteristic);
                c7484rq.T = 1;
                objQ = AbstractC6885pb3.q(3000L, c7217qq, c7484rq);
                if (objQ == xu) {
                    return xu;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        C2557Yp c2557Yp = (C2557Yp) objQ;
        if (c2557Yp == null) {
            return null;
        }
        ?? r9 = c2557Yp.b;
        if (c2557Yp.c == 0) {
            return r9;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(InterfaceC4174fU interfaceC4174fU) {
        C7752sq c7752sq;
        C8824wq c8824wq;
        B01 b01;
        if (interfaceC4174fU instanceof C7752sq) {
            c7752sq = (C7752sq) interfaceC4174fU;
            int i = c7752sq.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7752sq.V = i - Integer.MIN_VALUE;
            } else {
                c7752sq = new C7752sq(this, interfaceC4174fU);
            }
        } else {
            c7752sq = new C7752sq(this, interfaceC4174fU);
        }
        Object objH = c7752sq.T;
        Object obj = XU.O;
        int i2 = c7752sq.V;
        if (i2 == 0) {
            Gg3.i(objH);
            BluetoothGattCharacteristic bluetoothGattCharacteristic = this.n;
            if (bluetoothGattCharacteristic == null || !this.i) {
                return null;
            }
            B01 b02 = B01.a;
            c7752sq.R = this;
            c7752sq.S = b02;
            c7752sq.V = 1;
            objH = h(bluetoothGattCharacteristic, c7752sq);
            if (objH == obj) {
                return obj;
            }
            c8824wq = this;
            b01 = b02;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b01 = c7752sq.S;
            c8824wq = c7752sq.R;
            Gg3.i(objH);
        }
        b01.getClass();
        A01 a01D = B01.d((byte[]) objH);
        if (a01D == null) {
            return null;
        }
        c8824wq.j = a01D;
        return a01D;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x005f, code lost:
    
        r9 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(android.bluetooth.BluetoothGattCharacteristic r8, byte[] r9, defpackage.InterfaceC4174fU r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.C8556vq
            if (r0 == 0) goto L13
            r0 = r10
            vq r0 = (defpackage.C8556vq) r0
            int r1 = r0.T
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.T = r1
            goto L18
        L13:
            vq r0 = new vq
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.R
            XU r1 = defpackage.XU.O
            int r2 = r0.T
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            defpackage.Gg3.i(r10)
            goto L7a
        L28:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L30:
            defpackage.Gg3.i(r10)
            android.bluetooth.BluetoothGatt r10 = r7.d
            if (r10 != 0) goto L3a
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L3a:
            r7.e()
            boolean r2 = r7.e
            if (r2 == 0) goto L44
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L44:
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.SecurityException -> L5e
            r5 = 33
            if (r2 < r5) goto L52
            int r9 = defpackage.U0.a(r10, r8, r9)     // Catch: java.lang.SecurityException -> L5e
            if (r9 != 0) goto L5e
            r9 = r4
            goto L5f
        L52:
            r2 = 2
            r8.setWriteType(r2)     // Catch: java.lang.SecurityException -> L5e
            r8.setValue(r9)     // Catch: java.lang.SecurityException -> L5e
            boolean r9 = r10.writeCharacteristic(r8)     // Catch: java.lang.SecurityException -> L5e
            goto L5f
        L5e:
            r9 = r3
        L5f:
            if (r9 != 0) goto L64
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L64:
            boolean r9 = r7.e
            r10 = 0
            if (r9 == 0) goto L6a
            goto L7a
        L6a:
            uq r9 = new uq
            r9.<init>(r7, r10, r8)
            r0.T = r4
            r5 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r10 = defpackage.AbstractC6885pb3.q(r5, r9, r0)
            if (r10 != r1) goto L7a
            return r1
        L7a:
            aq r10 = (defpackage.C2933aq) r10
            if (r10 != 0) goto L81
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        L81:
            int r8 = r10.b
            if (r8 != 0) goto L86
            r3 = r4
        L86:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8824wq.k(android.bluetooth.BluetoothGattCharacteristic, byte[], fU):java.lang.Object");
    }
}
