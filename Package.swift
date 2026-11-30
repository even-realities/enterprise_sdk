// swift-tools-version: 5.9
import PackageDescription

// The release tag carries the verified binary; native/ios is the separate source package.
let package = Package(
    name: "EvenDevicesSDK",
    platforms: [.iOS(.v15)],
    products: [.library(name: "EvenDevicesSDK", targets: ["EvenDevicesSDK"])],
    targets: [.binaryTarget(name: "EvenDevicesSDK",
                           path: "spm/EvenDevicesSDK-0.1.0-beta.15.xcframework.zip")]
)
