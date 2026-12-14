package defpackage;

import android.content.Intent;
import android.os.Build;
import android.provider.ContactsContract;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: vh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8518vh extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ BU0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8518vh(BU0 bu0, int i) {
        super(0);
        this.P = i;
        this.Q = bu0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        String[] strArr;
        String[] strArr2;
        switch (this.P) {
            case 0:
                this.Q.f("android.permission.RECORD_AUDIO");
                break;
            case 1:
                this.Q.f("android.permission.RECORD_AUDIO");
                break;
            case 2:
                this.Q.f(AbstractC6079mb1.e("maya-backup-", new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date()), ".json"));
                break;
            case 3:
                this.Q.f(new String[]{"application/json", "text/plain", "application/octet-stream", "*/*"});
                break;
            case 4:
                this.Q.f(Build.VERSION.SDK_INT >= 31 ? new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"} : new String[]{"android.permission.ACCESS_FINE_LOCATION"});
                break;
            case 5:
                this.Q.f("*/*");
                break;
            case 6:
                this.Q.f(new String[]{"*/*"});
                break;
            case 7:
                this.Q.f(null);
                break;
            case 8:
                this.Q.f("android.permission.READ_CONTACTS");
                break;
            case 9:
                try {
                    this.Q.f(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI));
                    break;
                } catch (Throwable unused) {
                }
                break;
            case 10:
                try {
                    this.Q.f(new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI));
                    break;
                } catch (Throwable unused2) {
                }
                break;
            case 11:
                this.Q.f("android.permission.CAMERA");
                break;
            case 12:
                int i = Build.VERSION.SDK_INT;
                if (i >= 34) {
                    strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
                } else {
                    strArr = i >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
                }
                this.Q.f(strArr);
                break;
            case TYPE_UINT32_VALUE:
                this.Q.f("image/*");
                break;
            case TYPE_ENUM_VALUE:
                this.Q.f(new String[]{"*/*"});
                break;
            case TYPE_SFIXED32_VALUE:
                this.Q.f(new String[]{"android.permission.CALL_PHONE"});
                break;
            case 16:
                this.Q.f(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
                break;
            case TYPE_SINT32_VALUE:
                this.Q.f(new String[]{"android.permission.READ_CONTACTS"});
                break;
            case TYPE_SINT64_VALUE:
                this.Q.f(new String[]{"android.permission.SEND_SMS"});
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.Q.f(Build.VERSION.SDK_INT >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                break;
            case 20:
                this.Q.f(new String[]{"android.permission.READ_PHONE_STATE", "android.permission.ANSWER_PHONE_CALLS", "android.permission.READ_CALL_LOG"});
                break;
            case 21:
                this.Q.f(new String[]{"android.permission.BLUETOOTH_CONNECT"});
                break;
            case 22:
                this.Q.f(new String[]{"android.permission.POST_NOTIFICATIONS"});
                break;
            case 23:
                this.Q.f(new String[]{"android.permission.RECORD_AUDIO"});
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.Q.f(new String[]{"android.permission.CAMERA"});
                break;
            case 25:
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 34) {
                    strArr2 = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
                } else {
                    strArr2 = i2 >= 33 ? new String[]{"android.permission.READ_MEDIA_IMAGES"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
                }
                this.Q.f(strArr2);
                break;
            case 26:
                this.Q.f("android.permission.CAMERA");
                break;
            default:
                this.Q.f("android.permission.CAMERA");
                break;
        }
        return UG2.a;
    }
}
