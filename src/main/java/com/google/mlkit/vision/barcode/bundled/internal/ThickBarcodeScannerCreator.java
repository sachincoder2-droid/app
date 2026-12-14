package com.google.mlkit.vision.barcode.bundled.internal;

import android.content.Context;
import defpackage.AbstractBinderC6463o13;
import defpackage.BinderC6071mZ2;
import defpackage.BinderC9626zp1;
import defpackage.InterfaceC2270Vv0;
import defpackage.InterfaceC5391k13;
import defpackage.Q03;

/* JADX INFO: loaded from: classes2.dex */
public class ThickBarcodeScannerCreator extends AbstractBinderC6463o13 {
    public ThickBarcodeScannerCreator() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // defpackage.InterfaceC7266r13
    public InterfaceC5391k13 newBarcodeScanner(InterfaceC2270Vv0 interfaceC2270Vv0, Q03 q03) {
        return new BinderC6071mZ2((Context) BinderC9626zp1.i(interfaceC2270Vv0), q03);
    }
}
