package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0378Dq {
    public static final Ki3 g = new Ki3(20, 0);
    public static volatile C0378Dq h;
    public final Context a;
    public volatile InterfaceC0555Fi0 b;
    public volatile InterfaceC0139Bi0 c;
    public final C3639dU d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public final ConcurrentHashMap f = new ConcurrentHashMap();

    public C0378Dq(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ca A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:51:0x00c6, B:53:0x00ca, B:56:0x00d3), top: B:68:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d3 A[Catch: all -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0030, B:51:0x00c6, B:53:0x00ca, B:56:0x00d3), top: B:68:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, InterfaceC2245Vp interfaceC2245Vp, boolean z, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9092xq c9092xq;
        C8824wq c8824wq;
        C0378Dq c0378Dq;
        C0378Dq c0378Dq2;
        String str2;
        C8824wq c8824wq2;
        C8824wq c8824wq3;
        C8824wq c8824wq4;
        Enum enumG;
        String str3;
        EnumC3468cq enumC3468cq;
        if (interfaceC4174fU instanceof C9092xq) {
            c9092xq = (C9092xq) interfaceC4174fU;
            int i = c9092xq.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9092xq.X = i - Integer.MIN_VALUE;
            } else {
                c9092xq = new C9092xq(this, interfaceC4174fU);
            }
        } else {
            c9092xq = new C9092xq(this, interfaceC4174fU);
        }
        Object obj = c9092xq.V;
        XU xu = XU.O;
        int i2 = c9092xq.X;
        boolean z2 = false;
        if (i2 == 0) {
            Gg3.i(obj);
            c8824wq = (C8824wq) this.e.get(str);
            if (c8824wq != null) {
                if (c8824wq.i && (interfaceC2245Vp instanceof C2037Tp) && AbstractC2894ag3.b(c8824wq.l, ((C2037Tp) interfaceC2245Vp).a)) {
                    c8824wq.g = SystemClock.elapsedRealtime();
                    if (!z) {
                        return new C1829Rp(c8824wq, false);
                    }
                    c9092xq.R = this;
                    c9092xq.S = str;
                    c9092xq.T = interfaceC2245Vp;
                    c9092xq.U = c8824wq;
                    c9092xq.X = 1;
                    Object objI = c8824wq.i(c9092xq);
                    if (objI == xu) {
                        return xu;
                    }
                    c0378Dq2 = this;
                    str2 = str;
                    c8824wq2 = c8824wq;
                    obj = objI;
                } else {
                    c0378Dq2 = this;
                }
                c8824wq.c();
                c0378Dq = c0378Dq2;
            } else {
                c0378Dq = this;
            }
            c8824wq3 = new C8824wq(c0378Dq, str, interfaceC2245Vp);
            try {
                c9092xq.R = c0378Dq;
                c9092xq.S = str;
                c9092xq.T = c8824wq3;
                c9092xq.U = null;
                c9092xq.X = 2;
                enumG = c8824wq3.g(c9092xq);
                if (enumG == xu) {
                    return xu;
                }
                str3 = str;
                c8824wq4 = c8824wq3;
                obj = enumG;
                enumC3468cq = (EnumC3468cq) obj;
                if (enumC3468cq != null) {
                    C1725Qp c1725Qp = new C1725Qp(enumC3468cq);
                    c8824wq4.c();
                    return c1725Qp;
                }
                c0378Dq.e.put(str3, c8824wq4);
                c8824wq4.h = AbstractC5030if3.f(c8824wq4.p.d, null, 0, new C8020tq(c8824wq4, null), 3);
                return new C1829Rp(c8824wq4, true);
            } catch (Throwable th) {
                th = th;
                c8824wq4 = c8824wq3;
                if (!z2) {
                    c8824wq4.c();
                }
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8824wq4 = (C8824wq) c9092xq.T;
            str3 = c9092xq.S;
            c0378Dq = c9092xq.R;
            try {
                Gg3.i(obj);
                enumC3468cq = (EnumC3468cq) obj;
                if (enumC3468cq != null) {
                    C1725Qp c1725Qp2 = new C1725Qp(enumC3468cq);
                    c8824wq4.c();
                    return c1725Qp2;
                }
                c0378Dq.e.put(str3, c8824wq4);
                c8824wq4.h = AbstractC5030if3.f(c8824wq4.p.d, null, 0, new C8020tq(c8824wq4, null), 3);
                try {
                    return new C1829Rp(c8824wq4, true);
                } catch (Throwable th2) {
                    th = th2;
                    z2 = true;
                    if (!z2) {
                        c8824wq4.c();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (!z2) {
                    c8824wq4.c();
                }
                throw th;
            }
        }
        c8824wq2 = c9092xq.U;
        interfaceC2245Vp = (InterfaceC2245Vp) c9092xq.T;
        str2 = c9092xq.S;
        c0378Dq2 = c9092xq.R;
        Gg3.i(obj);
        A01 a01 = (A01) obj;
        if (a01 != null && a01.b) {
            return new C1829Rp(c8824wq2, false);
        }
        c8824wq = c8824wq2;
        str = str2;
        c8824wq.c();
        c0378Dq = c0378Dq2;
        c8824wq3 = new C8824wq(c0378Dq, str, interfaceC2245Vp);
        c9092xq.R = c0378Dq;
        c9092xq.S = str;
        c9092xq.T = c8824wq3;
        c9092xq.U = null;
        c9092xq.X = 2;
        enumG = c8824wq3.g(c9092xq);
        if (enumG == xu) {
            return xu;
        }
        str3 = str;
        c8824wq4 = c8824wq3;
        obj = enumG;
        enumC3468cq = (EnumC3468cq) obj;
        if (enumC3468cq != null) {
            C1725Qp c1725Qp3 = new C1725Qp(enumC3468cq);
            c8824wq4.c();
            return c1725Qp3;
        }
        c0378Dq.e.put(str3, c8824wq4);
        c8824wq4.h = AbstractC5030if3.f(c8824wq4.p.d, null, 0, new C8020tq(c8824wq4, null), 3);
        return new C1829Rp(c8824wq4, true);
    }

    public final BluetoothAdapter b() {
        Object systemService = this.a.getSystemService("bluetooth");
        BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
        if (bluetoothManager != null) {
            return bluetoothManager.getAdapter();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00af A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:41:0x00a9, B:43:0x00af, B:44:0x00b9, B:46:0x00bd, B:48:0x00c6, B:49:0x00cc, B:53:0x00e5, B:54:0x00ea, B:38:0x0098), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:41:0x00a9, B:43:0x00af, B:44:0x00b9, B:46:0x00bd, B:48:0x00c6, B:49:0x00cc, B:53:0x00e5, B:54:0x00ea, B:38:0x0098), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:41:0x00a9, B:43:0x00af, B:44:0x00b9, B:46:0x00bd, B:48:0x00c6, B:49:0x00cc, B:53:0x00e5, B:54:0x00ea, B:38:0x0098), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:41:0x00a9, B:43:0x00af, B:44:0x00b9, B:46:0x00bd, B:48:0x00c6, B:49:0x00cc, B:53:0x00e5, B:54:0x00ea, B:38:0x0098), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:41:0x00a9, B:43:0x00af, B:44:0x00b9, B:46:0x00bd, B:48:0x00c6, B:49:0x00cc, B:53:0x00e5, B:54:0x00ea, B:38:0x0098), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5 A[Catch: all -> 0x0032, TRY_ENTER, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002d, B:41:0x00a9, B:43:0x00af, B:44:0x00b9, B:46:0x00bd, B:48:0x00c6, B:49:0x00cc, B:53:0x00e5, B:54:0x00ea, B:38:0x0098), top: B:57:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object c(String str, InterfaceC2245Vp interfaceC2245Vp, InterfaceC4174fU interfaceC4174fU) {
        C9360yq c9360yq;
        C0378Dq c0378Dq;
        String str2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC2245Vp interfaceC2245Vp2;
        Object objPutIfAbsent;
        InterfaceC1933Sp interfaceC1933Sp;
        A01 a01;
        Object c4271fq;
        if (interfaceC4174fU instanceof C9360yq) {
            c9360yq = (C9360yq) interfaceC4174fU;
            int i = c9360yq.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9360yq.X = i - Integer.MIN_VALUE;
            } else {
                c9360yq = new C9360yq(this, interfaceC4174fU);
            }
        } else {
            c9360yq = new C9360yq(this, interfaceC4174fU);
        }
        Object objA = c9360yq.V;
        XU xu = XU.O;
        int i2 = c9360yq.X;
        EnumC3468cq enumC3468cq = EnumC3468cq.a0;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    interfaceC0460Ek1 = c9360yq.U;
                    str2 = c9360yq.T;
                    interfaceC2245Vp2 = c9360yq.S;
                    c0378Dq = (C0378Dq) c9360yq.R;
                    Gg3.i(objA);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) c9360yq.R;
                    Gg3.i(objA);
                }
                interfaceC1933Sp = (InterfaceC1933Sp) objA;
                if (interfaceC1933Sp instanceof C1725Qp) {
                    c4271fq = new C4003eq(((C1725Qp) interfaceC1933Sp).a);
                } else {
                    if (interfaceC1933Sp instanceof C1829Rp) {
                        throw new C6288nN();
                    }
                    a01 = ((C1829Rp) interfaceC1933Sp).a.j;
                    if (a01 == null) {
                        c4271fq = new C4003eq(enumC3468cq);
                    } else {
                        c4271fq = new C4271fq(a01, ((C1829Rp) interfaceC1933Sp).a.k, ((C1829Rp) interfaceC1933Sp).a.l);
                    }
                }
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return c4271fq;
            }
            Gg3.i(objA);
            B01 b01 = B01.a;
            String strA = B01.a(str);
            if (strA == null) {
                return new C4003eq(enumC3468cq);
            }
            EnumC3468cq enumC3468cqE = e(false);
            if (enumC3468cqE != null) {
                return new C4003eq(enumC3468cqE);
            }
            ConcurrentHashMap concurrentHashMap = this.f;
            Object objA2 = concurrentHashMap.get(strA);
            if (objA2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strA, (objA2 = AbstractC9162y53.a()))) != null) {
                objA2 = objPutIfAbsent;
            }
            InterfaceC0460Ek1 interfaceC0460Ek2 = (InterfaceC0460Ek1) objA2;
            c9360yq.R = this;
            c9360yq.S = interfaceC2245Vp;
            c9360yq.T = strA;
            c9360yq.U = interfaceC0460Ek2;
            c9360yq.X = 1;
            if (((C0772Hk1) interfaceC0460Ek2).d(c9360yq, null) == xu) {
                return xu;
            }
            c0378Dq = this;
            str2 = strA;
            interfaceC0460Ek1 = interfaceC0460Ek2;
            interfaceC2245Vp2 = interfaceC2245Vp;
            c9360yq.R = interfaceC0460Ek1;
            c9360yq.S = null;
            c9360yq.T = null;
            c9360yq.U = null;
            c9360yq.X = 2;
            objA = c0378Dq.a(str2, interfaceC2245Vp2, true, c9360yq);
            if (objA == xu) {
                return xu;
            }
            interfaceC1933Sp = (InterfaceC1933Sp) objA;
            if (interfaceC1933Sp instanceof C1725Qp) {
                c4271fq = new C4003eq(((C1725Qp) interfaceC1933Sp).a);
            } else {
                if (interfaceC1933Sp instanceof C1829Rp) {
                    throw new C6288nN();
                }
                a01 = ((C1829Rp) interfaceC1933Sp).a.j;
                if (a01 == null) {
                    c4271fq = new C4003eq(enumC3468cq);
                } else {
                    c4271fq = new C4271fq(a01, ((C1829Rp) interfaceC1933Sp).a.k, ((C1829Rp) interfaceC1933Sp).a.l);
                }
            }
            ((C0772Hk1) interfaceC0460Ek1).f(null);
            return c4271fq;
        } catch (Throwable th) {
            ((C0772Hk1) str).f(null);
            throw th;
        }
    }

    public final boolean d(String str) {
        C8824wq c8824wq;
        B01 b01 = B01.a;
        String strA = B01.a(str);
        if (strA == null || (c8824wq = (C8824wq) this.e.get(strA)) == null || !c8824wq.i) {
            return false;
        }
        if (e(false) == null) {
            return true;
        }
        AbstractC5030if3.f(this.d, null, 0, new C9628zq(this, null), 3);
        return false;
    }

    public final EnumC3468cq e(boolean z) {
        BluetoothAdapter bluetoothAdapterB;
        String[] strArr;
        Context context = this.a;
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        EnumC3468cq enumC3468cq = EnumC3468cq.O;
        if (!zHasSystemFeature || (bluetoothAdapterB = b()) == null) {
            return enumC3468cq;
        }
        int i = 0;
        if (z) {
            strArr = Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"} : new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        } else {
            strArr = Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_CONNECT"} : new String[0];
        }
        int length = strArr.length;
        while (true) {
            EnumC3468cq enumC3468cq2 = EnumC3468cq.P;
            if (i >= length) {
                try {
                    if (bluetoothAdapterB.isEnabled()) {
                        return null;
                    }
                    return EnumC3468cq.Q;
                } catch (SecurityException unused) {
                    return enumC3468cq2;
                }
            }
            if (AbstractC4986iW.d(context, strArr[i]) != 0) {
                return enumC3468cq2;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008c  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Enum f(long j, I i, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0066Aq c0066Aq;
        BluetoothLeScanner bluetoothLeScanner;
        C0170Bq c0170Bq;
        C4696hQ1 c4696hQ1;
        EnumC3468cq enumC3468cq = EnumC3468cq.P;
        if (interfaceC4174fU instanceof C0066Aq) {
            c0066Aq = (C0066Aq) interfaceC4174fU;
            int i2 = c0066Aq.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0066Aq.W = i2 - Integer.MIN_VALUE;
            } else {
                c0066Aq = new C0066Aq(this, interfaceC4174fU);
            }
        } else {
            c0066Aq = new C0066Aq(this, interfaceC4174fU);
        }
        Object obj = c0066Aq.U;
        XU xu = XU.O;
        int i3 = c0066Aq.W;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0170Bq = c0066Aq.T;
            c4696hQ1 = c0066Aq.S;
            bluetoothLeScanner = c0066Aq.R;
            try {
                Gg3.i(obj);
                try {
                    bluetoothLeScanner.stopScan(c0170Bq);
                } catch (Throwable unused) {
                }
                if (c4696hQ1.O) {
                    return EnumC3468cq.a0;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                try {
                    bluetoothLeScanner.stopScan(c0170Bq);
                } catch (Throwable unused2) {
                }
                throw th;
            }
        }
        Gg3.i(obj);
        EnumC3468cq enumC3468cqE = e(true);
        if (enumC3468cqE != null) {
            return enumC3468cqE;
        }
        try {
            BluetoothAdapter bluetoothAdapterB = b();
            BluetoothLeScanner bluetoothLeScanner2 = bluetoothAdapterB != null ? bluetoothAdapterB.getBluetoothLeScanner() : null;
            EnumC3468cq enumC3468cq2 = EnumC3468cq.Q;
            if (bluetoothLeScanner2 == null) {
                return enumC3468cq2;
            }
            C4696hQ1 c4696hQ2 = new C4696hQ1();
            C0170Bq c0170Bq2 = new C0170Bq(c4696hQ2, i);
            try {
                bluetoothLeScanner2.startScan((List<ScanFilter>) null, new ScanSettings.Builder().setScanMode(2).build(), c0170Bq2);
                try {
                    c0066Aq.getClass();
                    c0066Aq.R = bluetoothLeScanner2;
                    c0066Aq.S = c4696hQ2;
                    c0066Aq.T = c0170Bq2;
                    c0066Aq.W = 1;
                    if (R03.b(j, c0066Aq) == xu) {
                        return xu;
                    }
                    bluetoothLeScanner = bluetoothLeScanner2;
                    c4696hQ1 = c4696hQ2;
                    c0170Bq = c0170Bq2;
                    bluetoothLeScanner.stopScan(c0170Bq);
                    if (c4696hQ1.O) {
                        return EnumC3468cq.a0;
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    bluetoothLeScanner = bluetoothLeScanner2;
                    c0170Bq = c0170Bq2;
                    bluetoothLeScanner.stopScan(c0170Bq);
                    throw th;
                }
            } catch (IllegalStateException unused3) {
                return enumC3468cq2;
            }
        } catch (SecurityException unused4) {
            return enumC3468cq;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01e3 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:16:0x0041, B:115:0x0209, B:120:0x0216, B:121:0x0221, B:123:0x0225, B:124:0x022e, B:23:0x005a, B:105:0x01dd, B:107:0x01e3, B:109:0x01ee, B:111:0x01f2, B:116:0x020d, B:117:0x0212), top: B:132:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ee A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:16:0x0041, B:115:0x0209, B:120:0x0216, B:121:0x0221, B:123:0x0225, B:124:0x022e, B:23:0x005a, B:105:0x01dd, B:107:0x01e3, B:109:0x01ee, B:111:0x01f2, B:116:0x020d, B:117:0x0212), top: B:132:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01f2 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:16:0x0041, B:115:0x0209, B:120:0x0216, B:121:0x0221, B:123:0x0225, B:124:0x022e, B:23:0x005a, B:105:0x01dd, B:107:0x01e3, B:109:0x01ee, B:111:0x01f2, B:116:0x020d, B:117:0x0212), top: B:132:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0203 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x0204  */
    /* JADX WARN: Code duplicated, block: B:116:0x020d A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:16:0x0041, B:115:0x0209, B:120:0x0216, B:121:0x0221, B:123:0x0225, B:124:0x022e, B:23:0x005a, B:105:0x01dd, B:107:0x01e3, B:109:0x01ee, B:111:0x01f2, B:116:0x020d, B:117:0x0212), top: B:132:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0216 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:16:0x0041, B:115:0x0209, B:120:0x0216, B:121:0x0221, B:123:0x0225, B:124:0x022e, B:23:0x005a, B:105:0x01dd, B:107:0x01e3, B:109:0x01ee, B:111:0x01f2, B:116:0x020d, B:117:0x0212), top: B:132:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0221 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:16:0x0041, B:115:0x0209, B:120:0x0216, B:121:0x0221, B:123:0x0225, B:124:0x022e, B:23:0x005a, B:105:0x01dd, B:107:0x01e3, B:109:0x01ee, B:111:0x01f2, B:116:0x020d, B:117:0x0212), top: B:132:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0225 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:16:0x0041, B:115:0x0209, B:120:0x0216, B:121:0x0221, B:123:0x0225, B:124:0x022e, B:23:0x005a, B:105:0x01dd, B:107:0x01e3, B:109:0x01ee, B:111:0x01f2, B:116:0x020d, B:117:0x0212), top: B:132:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:124:0x022e A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #0 {all -> 0x0046, blocks: (B:16:0x0041, B:115:0x0209, B:120:0x0216, B:121:0x0221, B:123:0x0225, B:124:0x022e, B:23:0x005a, B:105:0x01dd, B:107:0x01e3, B:109:0x01ee, B:111:0x01f2, B:116:0x020d, B:117:0x0212), top: B:132:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:128:0x023e A[Catch: all -> 0x0189, TRY_ENTER, TryCatch #1 {all -> 0x0189, blocks: (B:95:0x01b4, B:97:0x01b8, B:99:0x01bc, B:101:0x01c0, B:84:0x0178, B:86:0x017e, B:89:0x018d, B:91:0x0191, B:128:0x023e, B:129:0x0243, B:81:0x0165), top: B:133:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x010d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:86:0x017e A[Catch: all -> 0x0189, TryCatch #1 {all -> 0x0189, blocks: (B:95:0x01b4, B:97:0x01b8, B:99:0x01bc, B:101:0x01c0, B:84:0x0178, B:86:0x017e, B:89:0x018d, B:91:0x0191, B:128:0x023e, B:129:0x0243, B:81:0x0165), top: B:133:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x018d A[Catch: all -> 0x0189, TryCatch #1 {all -> 0x0189, blocks: (B:95:0x01b4, B:97:0x01b8, B:99:0x01bc, B:101:0x01c0, B:84:0x0178, B:86:0x017e, B:89:0x018d, B:91:0x0191, B:128:0x023e, B:129:0x0243, B:81:0x0165), top: B:133:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0191 A[Catch: all -> 0x0189, TryCatch #1 {all -> 0x0189, blocks: (B:95:0x01b4, B:97:0x01b8, B:99:0x01bc, B:101:0x01c0, B:84:0x0178, B:86:0x017e, B:89:0x018d, B:91:0x0191, B:128:0x023e, B:129:0x0243, B:81:0x0165), top: B:133:0x0165 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b8 A[Catch: all -> 0x0189, TryCatch #1 {all -> 0x0189, blocks: (B:95:0x01b4, B:97:0x01b8, B:99:0x01bc, B:101:0x01c0, B:84:0x0178, B:86:0x017e, B:89:0x018d, B:91:0x0191, B:128:0x023e, B:129:0x0243, B:81:0x0165), top: B:133:0x0165 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    public final Object g(String str, String str2, int i, String str3, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0274Cq c0274Cq;
        String strA;
        byte[] bArr;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        C0378Dq c0378Dq;
        byte[] bArr2;
        C2037Tp c2037Tp;
        Object objPutIfAbsent;
        int i2;
        byte[] bArr3;
        InterfaceC1933Sp interfaceC1933Sp;
        C1829Rp c1829Rp;
        C8824wq c8824wq;
        Object objD;
        byte[] bArr4;
        C1829Rp c1829Rp2;
        C2037Tp c2037Tp2;
        C8824wq c8824wq2;
        Object c4003eq;
        A01 a01;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        byte[] bArr5;
        InterfaceC1933Sp interfaceC1933Sp2;
        C8824wq c8824wq3;
        Object objD2;
        C8824wq c8824wq4;
        ?? r3 = 1;
        if (interfaceC4174fU instanceof C0274Cq) {
            c0274Cq = (C0274Cq) interfaceC4174fU;
            int i3 = c0274Cq.a0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0274Cq.a0 = i3 - Integer.MIN_VALUE;
            } else {
                c0274Cq = new C0274Cq(this, interfaceC4174fU);
            }
        } else {
            c0274Cq = new C0274Cq(this, interfaceC4174fU);
        }
        Object objA = c0274Cq.Y;
        XU xu = XU.O;
        int i4 = c0274Cq.a0;
        EnumC3468cq enumC3468cq = EnumC3468cq.a0;
        try {
            try {
                if (i4 == 0) {
                    Gg3.i(objA);
                    B01 b01 = B01.a;
                    strA = B01.a(str);
                    if (strA == null) {
                        return new C4003eq(enumC3468cq);
                    }
                    if (1 > i || i >= 9) {
                        bArr = null;
                    } else {
                        String lowerCase = AbstractC5868ln2.s0(str3).toString().toLowerCase(Locale.ROOT);
                        int iHashCode = lowerCase.hashCode();
                        if (iHashCode != -868304044) {
                            if (iHashCode != 3551) {
                                if (iHashCode == 109935 && lowerCase.equals("off")) {
                                    i2 = 0;
                                    bArr = new byte[]{(byte) i, (byte) i2};
                                } else {
                                    bArr = null;
                                }
                            } else if (lowerCase.equals("on")) {
                                i2 = 1;
                                bArr = new byte[]{(byte) i, (byte) i2};
                            } else {
                                bArr = null;
                            }
                        } else if (lowerCase.equals("toggle")) {
                            i2 = 2;
                            bArr = new byte[]{(byte) i, (byte) i2};
                        } else {
                            bArr = null;
                        }
                    }
                    if (bArr == null) {
                        return new C4003eq(enumC3468cq);
                    }
                    C2037Tp c2037Tp3 = new C2037Tp(str2);
                    EnumC3468cq enumC3468cqE = e(false);
                    if (enumC3468cqE != null) {
                        return new C4003eq(enumC3468cqE);
                    }
                    ConcurrentHashMap concurrentHashMap = this.f;
                    Object objA2 = concurrentHashMap.get(strA);
                    if (objA2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strA, (objA2 = AbstractC9162y53.a()))) != null) {
                        objA2 = objPutIfAbsent;
                    }
                    interfaceC0460Ek1 = (InterfaceC0460Ek1) objA2;
                    c0274Cq.R = this;
                    c0274Cq.S = strA;
                    c0274Cq.T = bArr;
                    c0274Cq.U = c2037Tp3;
                    c0274Cq.V = interfaceC0460Ek1;
                    c0274Cq.a0 = 1;
                    if (((C0772Hk1) interfaceC0460Ek1).d(c0274Cq, null) == xu) {
                        return xu;
                    }
                    c0378Dq = this;
                    bArr2 = bArr;
                    c2037Tp = c2037Tp3;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                c1829Rp2 = c0274Cq.X;
                                c8824wq2 = c0274Cq.W;
                                InterfaceC0460Ek1 interfaceC0460Ek3 = c0274Cq.V;
                                C2037Tp c2037Tp4 = c0274Cq.U;
                                bArr4 = c0274Cq.T;
                                String str4 = (String) c0274Cq.S;
                                C0378Dq c0378Dq2 = (C0378Dq) c0274Cq.R;
                                try {
                                    Gg3.i(objA);
                                    strA = str4;
                                    interfaceC0460Ek1 = interfaceC0460Ek3;
                                    c2037Tp2 = c2037Tp4;
                                    c0378Dq = c0378Dq2;
                                    a01 = (A01) objA;
                                    if (a01 != null && !c1829Rp2.b && bArr4[1] != 2) {
                                        c8824wq2.c();
                                        c0274Cq.R = bArr4;
                                        c0274Cq.S = interfaceC0460Ek1;
                                        c0274Cq.T = null;
                                        c0274Cq.U = null;
                                        c0274Cq.V = null;
                                        c0274Cq.W = null;
                                        c0274Cq.X = null;
                                        c0274Cq.a0 = 4;
                                        objA = c0378Dq.a(strA, c2037Tp2, false, c0274Cq);
                                        if (objA == xu) {
                                            return xu;
                                        }
                                        interfaceC0460Ek2 = interfaceC0460Ek1;
                                        bArr5 = bArr4;
                                        interfaceC1933Sp2 = (InterfaceC1933Sp) objA;
                                        if (interfaceC1933Sp2 instanceof C1725Qp) {
                                            c4003eq = new C4003eq(((C1725Qp) interfaceC1933Sp2).a);
                                        } else {
                                            if (interfaceC1933Sp2 instanceof C1829Rp) {
                                                throw new C6288nN();
                                            }
                                            c8824wq3 = ((C1829Rp) interfaceC1933Sp2).a;
                                            c0274Cq.R = interfaceC0460Ek2;
                                            c0274Cq.S = c8824wq3;
                                            c0274Cq.a0 = 5;
                                            objD2 = c8824wq3.d(bArr5, c0274Cq);
                                            if (objD2 == xu) {
                                                return xu;
                                            }
                                            objA = objD2;
                                            c8824wq4 = c8824wq3;
                                        }
                                        interfaceC0460Ek1 = interfaceC0460Ek2;
                                        ((C0772Hk1) interfaceC0460Ek1).f(null);
                                        return c4003eq;
                                    }
                                    interfaceC0460Ek2 = interfaceC0460Ek1;
                                    if (a01 == null) {
                                        c8824wq2.c();
                                        c4003eq = new C4003eq(EnumC3468cq.R);
                                    } else if (a01.b) {
                                        c4003eq = new C4271fq(a01, c8824wq2.k, c8824wq2.l);
                                    } else {
                                        c8824wq2.c();
                                        c4003eq = new C4003eq(enumC3468cq);
                                    }
                                    interfaceC0460Ek1 = interfaceC0460Ek2;
                                    ((C0772Hk1) interfaceC0460Ek1).f(null);
                                    return c4003eq;
                                } catch (Throwable th) {
                                    th = th;
                                    r3 = interfaceC0460Ek3;
                                }
                            } else {
                                if (i4 == 4) {
                                    interfaceC0460Ek2 = (InterfaceC0460Ek1) c0274Cq.S;
                                    bArr5 = (byte[]) c0274Cq.R;
                                    Gg3.i(objA);
                                    interfaceC1933Sp2 = (InterfaceC1933Sp) objA;
                                    if (interfaceC1933Sp2 instanceof C1725Qp) {
                                        c4003eq = new C4003eq(((C1725Qp) interfaceC1933Sp2).a);
                                    } else {
                                        if (interfaceC1933Sp2 instanceof C1829Rp) {
                                            throw new C6288nN();
                                        }
                                        c8824wq3 = ((C1829Rp) interfaceC1933Sp2).a;
                                        c0274Cq.R = interfaceC0460Ek2;
                                        c0274Cq.S = c8824wq3;
                                        c0274Cq.a0 = 5;
                                        objD2 = c8824wq3.d(bArr5, c0274Cq);
                                        if (objD2 == xu) {
                                            return xu;
                                        }
                                        objA = objD2;
                                        c8824wq4 = c8824wq3;
                                    }
                                    interfaceC0460Ek1 = interfaceC0460Ek2;
                                    ((C0772Hk1) interfaceC0460Ek1).f(null);
                                    return c4003eq;
                                }
                                if (i4 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c8824wq4 = (C8824wq) c0274Cq.S;
                                interfaceC0460Ek2 = (InterfaceC0460Ek1) c0274Cq.R;
                                Gg3.i(objA);
                            }
                            a01 = (A01) objA;
                            c8824wq2 = c8824wq4;
                            if (a01 == null) {
                                c8824wq2.c();
                                c4003eq = new C4003eq(EnumC3468cq.R);
                            } else if (a01.b) {
                                c8824wq2.c();
                                c4003eq = new C4003eq(enumC3468cq);
                            } else {
                                c4003eq = new C4271fq(a01, c8824wq2.k, c8824wq2.l);
                            }
                            interfaceC0460Ek1 = interfaceC0460Ek2;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            return c4003eq;
                        }
                        InterfaceC0460Ek1 interfaceC0460Ek4 = c0274Cq.V;
                        C2037Tp c2037Tp5 = c0274Cq.U;
                        byte[] bArr6 = c0274Cq.T;
                        strA = (String) c0274Cq.S;
                        c0378Dq = (C0378Dq) c0274Cq.R;
                        try {
                            Gg3.i(objA);
                            c2037Tp = c2037Tp5;
                            bArr3 = bArr6;
                            interfaceC0460Ek1 = interfaceC0460Ek4;
                            interfaceC1933Sp = (InterfaceC1933Sp) objA;
                            if (interfaceC1933Sp instanceof C1725Qp) {
                                c4003eq = new C4003eq(((C1725Qp) interfaceC1933Sp).a);
                            } else {
                                if (interfaceC1933Sp instanceof C1829Rp) {
                                    throw new C6288nN();
                                }
                                c1829Rp = (C1829Rp) interfaceC1933Sp;
                                c8824wq = c1829Rp.a;
                                c0274Cq.R = c0378Dq;
                                c0274Cq.S = strA;
                                c0274Cq.T = bArr3;
                                c0274Cq.U = c2037Tp;
                                c0274Cq.V = interfaceC0460Ek1;
                                c0274Cq.W = c8824wq;
                                c0274Cq.X = c1829Rp;
                                c0274Cq.a0 = 3;
                                objD = c8824wq.d(bArr3, c0274Cq);
                                if (objD == xu) {
                                    return xu;
                                }
                                bArr4 = bArr3;
                                c1829Rp2 = c1829Rp;
                                objA = objD;
                                c2037Tp2 = c2037Tp;
                                c8824wq2 = c8824wq;
                                a01 = (A01) objA;
                                if (a01 != null) {
                                }
                                interfaceC0460Ek2 = interfaceC0460Ek1;
                                if (a01 == null) {
                                    c8824wq2.c();
                                    c4003eq = new C4003eq(EnumC3468cq.R);
                                } else if (a01.b) {
                                    c8824wq2.c();
                                    c4003eq = new C4003eq(enumC3468cq);
                                } else {
                                    c4003eq = new C4271fq(a01, c8824wq2.k, c8824wq2.l);
                                }
                                interfaceC0460Ek1 = interfaceC0460Ek2;
                            }
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            return c4003eq;
                        } catch (Throwable th2) {
                            th = th2;
                            r3 = interfaceC0460Ek4;
                        }
                        ((C0772Hk1) r3).f(null);
                        throw th;
                    }
                    InterfaceC0460Ek1 interfaceC0460Ek5 = c0274Cq.V;
                    c2037Tp = c0274Cq.U;
                    byte[] bArr7 = c0274Cq.T;
                    strA = (String) c0274Cq.S;
                    c0378Dq = (C0378Dq) c0274Cq.R;
                    Gg3.i(objA);
                    bArr2 = bArr7;
                    interfaceC0460Ek1 = interfaceC0460Ek5;
                }
                c0274Cq.R = c0378Dq;
                c0274Cq.S = strA;
                c0274Cq.T = bArr3;
                c0274Cq.U = c2037Tp;
                c0274Cq.V = interfaceC0460Ek1;
                c0274Cq.a0 = 2;
                objA = c0378Dq.a(strA, c2037Tp, false, c0274Cq);
                if (objA == xu) {
                    return xu;
                }
                interfaceC1933Sp = (InterfaceC1933Sp) objA;
                if (interfaceC1933Sp instanceof C1725Qp) {
                    c4003eq = new C4003eq(((C1725Qp) interfaceC1933Sp).a);
                } else {
                    if (interfaceC1933Sp instanceof C1829Rp) {
                        throw new C6288nN();
                    }
                    c1829Rp = (C1829Rp) interfaceC1933Sp;
                    c8824wq = c1829Rp.a;
                    c0274Cq.R = c0378Dq;
                    c0274Cq.S = strA;
                    c0274Cq.T = bArr3;
                    c0274Cq.U = c2037Tp;
                    c0274Cq.V = interfaceC0460Ek1;
                    c0274Cq.W = c8824wq;
                    c0274Cq.X = c1829Rp;
                    c0274Cq.a0 = 3;
                    objD = c8824wq.d(bArr3, c0274Cq);
                    if (objD == xu) {
                        return xu;
                    }
                    bArr4 = bArr3;
                    c1829Rp2 = c1829Rp;
                    objA = objD;
                    c2037Tp2 = c2037Tp;
                    c8824wq2 = c8824wq;
                    a01 = (A01) objA;
                    if (a01 != null) {
                    }
                    interfaceC0460Ek2 = interfaceC0460Ek1;
                    if (a01 == null) {
                        c8824wq2.c();
                        c4003eq = new C4003eq(EnumC3468cq.R);
                    } else if (a01.b) {
                        c8824wq2.c();
                        c4003eq = new C4003eq(enumC3468cq);
                    } else {
                        c4003eq = new C4271fq(a01, c8824wq2.k, c8824wq2.l);
                    }
                    interfaceC0460Ek1 = interfaceC0460Ek2;
                }
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                return c4003eq;
            } catch (Throwable th3) {
                th = th3;
                r3 = interfaceC0460Ek1;
            }
            bArr3 = bArr2;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
