package defpackage;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.ParcelUuid;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Bq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0170Bq extends ScanCallback {
    public final /* synthetic */ C4696hQ1 a;
    public final /* synthetic */ InterfaceC0139Bi0 b;

    public C0170Bq(C4696hQ1 c4696hQ1, I i) {
        this.a = c4696hQ1;
        this.b = i;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[RETURN] */
    public final void a(ScanResult scanResult) {
        Object nu1;
        String deviceName;
        String strA;
        List<ParcelUuid> serviceUuids;
        try {
            ScanRecord scanRecord = scanResult.getScanRecord();
            if (scanRecord == null || (deviceName = scanRecord.getDeviceName()) == null) {
                try {
                    nu1 = scanResult.getDevice().getName();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (nu1 instanceof NU1) {
                    nu1 = null;
                }
                deviceName = (String) nu1;
                if (deviceName == null) {
                    deviceName = "";
                }
            }
            if (scanRecord != null && (serviceUuids = scanRecord.getServiceUuids()) != null && !serviceUuids.isEmpty()) {
                Iterator<T> it = serviceUuids.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (AbstractC2894ag3.b(((ParcelUuid) it.next()).getUuid(), B01.b)) {
                        }
                    } else if (!AbstractC8011tn2.u(deviceName, "MAYA-", false)) {
                        return;
                    }
                }
            } else if (!AbstractC8011tn2.u(deviceName, "MAYA-", false)) {
                return;
            }
            B01 b01 = B01.a;
            String address = scanResult.getDevice().getAddress();
            if (address == null || (strA = B01.a(address)) == null) {
                return;
            }
            this.b.k(new C3735dq(strA, scanResult.getRssi(), deviceName));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onBatchScanResults(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((ScanResult) it.next());
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i) {
        this.a.O = true;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i, ScanResult scanResult) {
        a(scanResult);
    }
}
