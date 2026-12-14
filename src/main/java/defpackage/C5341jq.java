package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;
import java.util.UUID;

/* JADX INFO: renamed from: jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5341jq extends BluetoothGattCallback {
    public final /* synthetic */ C8824wq a;
    public final /* synthetic */ C0378Dq b;

    public C5341jq(C8824wq c8824wq, C0378Dq c0378Dq) {
        this.a = c8824wq;
        this.b = c0378Dq;
    }

    public final boolean a(BluetoothGatt bluetoothGatt) {
        BluetoothGatt bluetoothGatt2 = this.a.d;
        return bluetoothGatt2 == null || bluetoothGatt2 == bluetoothGatt;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (Build.VERSION.SDK_INT >= 33 || !a(bluetoothGatt)) {
            return;
        }
        C8824wq.a(this.a, bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue());
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (Build.VERSION.SDK_INT >= 33 || !a(bluetoothGatt)) {
            return;
        }
        C2053Tt c2053Tt = this.a.c;
        UUID uuid = bluetoothGattCharacteristic.getUuid();
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null) {
            value = new byte[0];
        }
        c2053Tt.s(new C2557Yp(uuid, value, i));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        if (a(bluetoothGatt)) {
            this.a.c.s(new C2933aq(bluetoothGattCharacteristic.getUuid(), i));
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i, int i2) {
        if (a(bluetoothGatt)) {
            boolean z = i2 == 2 && i == 0;
            if (!z) {
                this.a.e = true;
            }
            this.a.c.s(new C2349Wp(z));
            if (z || !this.a.i) {
                return;
            }
            AbstractC5030if3.f(this.b.d, null, 0, new C5074iq(this.a, null), 3);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        if (a(bluetoothGatt)) {
            this.a.c.s(new C2453Xp());
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        if (a(bluetoothGatt)) {
            this.a.c.s(new C2661Zp(i));
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        if (a(bluetoothGatt)) {
            C8824wq.a(this.a, bluetoothGattCharacteristic.getUuid(), bArr);
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, int i) {
        if (a(bluetoothGatt)) {
            this.a.c.s(new C2557Yp(bluetoothGattCharacteristic.getUuid(), bArr, i));
        }
    }
}
