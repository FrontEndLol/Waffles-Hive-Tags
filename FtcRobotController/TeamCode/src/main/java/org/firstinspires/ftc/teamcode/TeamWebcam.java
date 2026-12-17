package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

public class TeamWebcam {
    private Position cameraPose = new Position(WebcamConstants.DISTANCE_UNIT, WebcamConstants.X, WebcamConstants.Y, WebcamConstants.Z, WebcamConstants.ACQUISITION_TIME);
    private YawPitchRollAngles cameraAngles = new YawPitchRollAngles(WebcamConstants.ANGLE_UNIT, WebcamConstants.YAW, WebcamConstants.PITCH, WebcamConstants.ROLL, WebcamConstants.ACQUISITION_TIME);
    private AprilTagProcessor aprilTagProcessor;
    private VisionPortal visionPortal;

    /**
     * Method to instantiate Webcam - please use in init() of teleop and auto
     * @param hwMap - HardwareMap only accessabile in Teleop pass in to get Webcam configured in code
     */
    public void init(HardwareMap hwMap) {
        if (visionPortal != null)
            return;

        aprilTagProcessor = new AprilTagProcessor.Builder()
                .setDrawTagID(true)
                .setDrawTagOutline(true)
                .setDrawAxes(true)
                .setCameraPose(cameraPose, cameraAngles)
                // Comment this out if you want to see all april tags
                .setTagFamily(AprilTagProcessor.TagFamily.TAG_36h11)
                .setDrawCubeProjection(true)
                // Change this as needed
                .setOutputUnits(DistanceUnit.INCH, AngleUnit.DEGREES)
                .build();

        VisionPortal.Builder builder = new VisionPortal.Builder();

        builder.setCamera(hwMap.get(WebcamName.class, WebcamConstants.CAMERA_NAME));
        builder.setCameraResolution(WebcamConstants.CAMERA_RESOLUTION);
        builder.setStreamFormat(WebcamConstants.STREAM_FORMAT);
        builder.addProcessor(aprilTagProcessor);

        visionPortal = builder.build();
    }

}