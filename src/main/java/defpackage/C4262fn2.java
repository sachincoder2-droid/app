package defpackage;

import java.io.IOException;

/* JADX INFO: renamed from: fn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4262fn2 extends IOException {
    public final int O;

    /* JADX WARN: Illegal instructions before constructor call */
    public C4262fn2(int i) {
        String str;
        switch (i) {
            case 1:
                str = "NO_ERROR";
                break;
            case 2:
                str = "PROTOCOL_ERROR";
                break;
            case 3:
                str = "INTERNAL_ERROR";
                break;
            case 4:
                str = "FLOW_CONTROL_ERROR";
                break;
            case 5:
                str = "SETTINGS_TIMEOUT";
                break;
            case 6:
                str = "STREAM_CLOSED";
                break;
            case 7:
                str = "FRAME_SIZE_ERROR";
                break;
            case 8:
                str = "REFUSED_STREAM";
                break;
            case 9:
                str = "CANCEL";
                break;
            case 10:
                str = "COMPRESSION_ERROR";
                break;
            case 11:
                str = "CONNECT_ERROR";
                break;
            case 12:
                str = "ENHANCE_YOUR_CALM";
                break;
            case TYPE_UINT32_VALUE:
                str = "INADEQUATE_SECURITY";
                break;
            case TYPE_ENUM_VALUE:
                str = "HTTP_1_1_REQUIRED";
                break;
            default:
                str = "null";
                break;
        }
        super("stream was reset: ".concat(str));
        this.O = i;
    }
}
