package com.sonora.player.drive;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;

/* loaded from: classes.dex */
public final class ErrorEnvelope {
    public static final Companion Companion = new Companion();
    public final Body error;

    public final class Body {
        public final List errors;
        public final String message;
        public static final Companion Companion = new Companion();
        public static final KSerializer[] $childSerializers = {null, new ArrayListSerializer(ErrorEnvelope$Detail$$serializer.INSTANCE)};

        public final class Companion {
            public final KSerializer serializer() {
                return ErrorEnvelope$Body$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Body(int i, String str, List list) {
            if ((i & 1) == 0) {
                this.message = null;
            } else {
                this.message = str;
            }
            if ((i & 2) == 0) {
                this.errors = null;
            } else {
                this.errors = list;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Body)) {
                return false;
            }
            Body body = (Body) obj;
            return Intrinsics.areEqual(this.message, body.message) && Intrinsics.areEqual(this.errors, body.errors);
        }

        public final int hashCode() {
            String str = this.message;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            List list = this.errors;
            return hashCode + (list != null ? list.hashCode() : 0);
        }

        public final String toString() {
            return "Body(message=" + this.message + ", errors=" + this.errors + ")";
        }
    }

    public final class Companion {
        public final KSerializer serializer() {
            return ErrorEnvelope$$serializer.INSTANCE;
        }
    }

    public final class Detail {
        public static final Companion Companion = new Companion();
        public final String message;
        public final String reason;

        public final class Companion {
            public final KSerializer serializer() {
                return ErrorEnvelope$Detail$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Detail(int i, String str, String str2) {
            if ((i & 1) == 0) {
                this.reason = null;
            } else {
                this.reason = str;
            }
            if ((i & 2) == 0) {
                this.message = null;
            } else {
                this.message = str2;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Detail)) {
                return false;
            }
            Detail detail = (Detail) obj;
            return Intrinsics.areEqual(this.reason, detail.reason) && Intrinsics.areEqual(this.message, detail.message);
        }

        public final int hashCode() {
            String str = this.reason;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            return "Detail(reason=" + this.reason + ", message=" + this.message + ")";
        }
    }

    public /* synthetic */ ErrorEnvelope(int i, Body body) {
        if ((i & 1) == 0) {
            this.error = null;
        } else {
            this.error = body;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ErrorEnvelope) && Intrinsics.areEqual(this.error, ((ErrorEnvelope) obj).error);
    }

    public final int hashCode() {
        Body body = this.error;
        if (body == null) {
            return 0;
        }
        return body.hashCode();
    }

    public final String toString() {
        return "ErrorEnvelope(error=" + this.error + ")";
    }
}
