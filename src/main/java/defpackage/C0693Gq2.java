package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.nfc.NfcAdapter;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;

/* JADX INFO: renamed from: Gq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0693Gq2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ R82 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0693Gq2(Context context, R82 r82, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = r82;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0693Gq2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0693Gq2 c0693Gq2 = new C0693Gq2(this.T, this.U, interfaceC4174fU);
        c0693Gq2.S = obj;
        return c0693Gq2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Object nu2;
        Gg3.i(obj);
        Context applicationContext = this.T.getApplicationContext();
        try {
            int iOrdinal = this.U.ordinal();
            if (iOrdinal == 1) {
                try {
                    Object systemService = applicationContext.getSystemService("bluetooth");
                    BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
                    nu2 = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
                } catch (Throwable th) {
                    nu2 = new NU1(th);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                if (((BluetoothAdapter) nu2) == null) {
                    nu1 = "is phone me Bluetooth nahi mila.";
                } else {
                    nu1 = null;
                }
            } else if (iOrdinal == 2) {
                Object systemService2 = applicationContext.getSystemService("phone");
                TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
                if (SubscriptionManager.getDefaultDataSubscriptionId() == -1 && telephonyManager != null && telephonyManager.getSimState() == 1) {
                    nu1 = "phone me SIM nahi hai.";
                } else {
                    nu1 = null;
                }
            } else if (iOrdinal == 5 && NfcAdapter.getDefaultAdapter(applicationContext) == null) {
                nu1 = "is phone me NFC nahi hai.";
            } else {
                nu1 = null;
            }
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (nu1 instanceof NU1) {
            return null;
        }
        return nu1;
    }
}
