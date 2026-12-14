package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class N2 extends AbstractC7301r83 {
    public final /* synthetic */ int b;
    public final /* synthetic */ C8967xN c;
    public final /* synthetic */ String d;
    public final /* synthetic */ I2 e;

    public /* synthetic */ N2(C8967xN c8967xN, String str, I2 i2, int i) {
        this.b = i;
        this.c = c8967xN;
        this.d = str;
        this.e = i2;
    }

    @Override // defpackage.AbstractC7301r83
    public final void f(Object obj) {
        switch (this.b) {
            case 0:
                C8967xN c8967xN = this.c;
                LinkedHashMap linkedHashMap = c8967xN.b;
                String str = this.d;
                Object obj2 = linkedHashMap.get(str);
                I2 i2 = this.e;
                if (obj2 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + i2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue = ((Number) obj2).intValue();
                ArrayList arrayList = c8967xN.d;
                arrayList.add(str);
                try {
                    c8967xN.b(iIntValue, i2, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                C8967xN c8967xN2 = this.c;
                LinkedHashMap linkedHashMap2 = c8967xN2.b;
                String str2 = this.d;
                Object obj3 = linkedHashMap2.get(str2);
                I2 i3 = this.e;
                if (obj3 == null) {
                    throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + i3 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
                }
                int iIntValue2 = ((Number) obj3).intValue();
                ArrayList arrayList2 = c8967xN2.d;
                arrayList2.add(str2);
                try {
                    c8967xN2.b(iIntValue2, i3, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str2);
                    throw e2;
                }
        }
    }

    @Override // defpackage.AbstractC7301r83
    public final void i() {
        switch (this.b) {
            case 0:
                this.c.d(this.d);
                break;
            default:
                this.c.d(this.d);
                break;
        }
    }
}
