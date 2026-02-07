/**
 * Represent single point of cpu metric data
 */
export interface DataPoint {
    timestamp: string;
    average: number;
    unit: string;
}

/**
 * Represent the respone from the backend server include list of DataPoints
 */
export interface DataResponse {

    ip: string;
    start: string;
    end: string;
    interval: number;
    dataPoints: DataPoint[];
}
