package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: pO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6831pO2 extends AudioDeviceCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C6831pO2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v5, types: [Q50] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        ?? arrayList;
        switch (this.a) {
            case 0:
                if (audioDeviceInfoArr != null) {
                    arrayList = new ArrayList(audioDeviceInfoArr.length);
                    for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                        arrayList.add(Integer.valueOf(audioDeviceInfo.getId()));
                    }
                } else {
                    arrayList = 0;
                }
                if (arrayList == 0) {
                    arrayList = Q50.O;
                }
                Set set = ((AO2) this.b).T;
                ((AO2) this.b).T = B52.g(set, arrayList);
                List list = AbstractC0286Ct.a;
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!set.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                            ((AO2) this.b).F = true;
                            AO2.C((AO2) this.b);
                            break;
                        }
                    }
                    break;
                }
                break;
            case 1:
                ((AO2) this.b).d1 = true;
                ((AO2) this.b).c1.incrementAndGet();
                break;
            default:
                C1414Np0.a((C1414Np0) this.b, audioDeviceInfoArr, true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v5, types: [Q50] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        ?? arrayList;
        switch (this.a) {
            case 0:
                if (audioDeviceInfoArr != null) {
                    arrayList = new ArrayList(audioDeviceInfoArr.length);
                    for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                        arrayList.add(Integer.valueOf(audioDeviceInfo.getId()));
                    }
                } else {
                    arrayList = 0;
                }
                if (arrayList == 0) {
                    arrayList = Q50.O;
                }
                AO2 ao2 = (AO2) this.b;
                ao2.T = B52.e(ao2.T, AbstractC6552oM.t0(arrayList));
                if (!arrayList.isEmpty()) {
                    ((AO2) this.b).F = true;
                    AO2.C((AO2) this.b);
                }
                break;
            case 1:
                ((AO2) this.b).d1 = true;
                ((AO2) this.b).c1.incrementAndGet();
                break;
            default:
                C1414Np0.a((C1414Np0) this.b, audioDeviceInfoArr, false);
                break;
        }
    }
}
