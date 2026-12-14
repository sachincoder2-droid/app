package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.AbstractC6588oV;
import defpackage.C0462El;
import defpackage.C3303cD;
import defpackage.VE2;

/* JADX INFO: loaded from: classes.dex */
public class CctBackendFactory {
    public VE2 create(AbstractC6588oV abstractC6588oV) {
        Context context = ((C0462El) abstractC6588oV).a;
        C0462El c0462El = (C0462El) abstractC6588oV;
        return new C3303cD(context, c0462El.b, c0462El.c);
    }
}
